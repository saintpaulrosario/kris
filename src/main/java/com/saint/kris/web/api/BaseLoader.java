package com.saint.kris.web.api;

import com.saint.kris.model.FileMultipartFile;
import com.saint.kris.model.MediaRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

@Slf4j
//@ConditionalOnProperty(name = "data.loader.init", havingValue = "true")
public abstract class BaseLoader {

    @Value("${data.loader.base-folder-path}")
    private String baseFolderPath;

    public boolean isRowEmpty(Row row) {
        if (row == null || row.getRowNum() < 1) {
            return true;
        }
        if(row.getCell(0) == null || row.getCell(1) == null){
            return true;
        }

        for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                if (cell.getCellType() == CellType.STRING && !cell.getStringCellValue().trim().isEmpty()) {
                    return false;
                } else if (cell.getCellType() == CellType.NUMERIC) {
                    return false;
                }
            }
        }
        return true;
    }
    // //MultipartFile multipartFile = new FileMultipartFile(file, Files.probeContentType(file.toPath()));
    public Optional<File> getFile(int ordinal, String folderName) {
        log.info("Getting file for ordinal {} in folder {}",ordinal,folderName);
        String path = baseFolderPath + ("sound".equals(folderName) ? "/sound" : "/image");

        File folder = new File(path);
        if (!folder.isDirectory() || !folder.canRead()) {
            return null;
        }

        File[] files = folder.listFiles((dir, name) -> name.startsWith(ordinal + "."));

        if (files == null || files.length == 0) {
            return null;
        }

        File file = files[0];

        if (!file.isFile() || !file.canRead()) {
            return null;
        }

        return Optional.of(file);
    }

    public MediaRequest getMediaRequest(File file) {
        try {

            MultipartFile multipartFile = new  FileMultipartFile(file, Files.probeContentType(file.toPath()));
            String checkSum = DigestUtils.sha256Hex(multipartFile.getInputStream());


            Metadata metadata = new Metadata();

            Tika tika = new Tika();

            String content = tika.parseToString(
                    multipartFile.getInputStream(),
                    metadata
            );
            Map<String, Object> mapping = new HashMap<>();
            for (String name : metadata.names()) {
                mapping.put(name, metadata.get(name));
            }


            return MediaRequest.builder()
                    .payload(multipartFile.getBytes())
                    .contentType(multipartFile.getContentType())
                    .size(multipartFile.getSize())
                    .checkSum(checkSum)
                    .metadata(mapping)
                    .build();
        } catch (IOException | TikaException e) {
            throw new RuntimeException(e);
        }
    }


    public List<MediaRequest> getMediaRequest(List<Integer> ordinals, Integer dialectOrdinal,
                                        Integer refOrdinal, Integer rank, String folder
    ){
        List<MediaRequest> requests = new ArrayList<>();
        for(Integer ordinal : ordinals){
            MultipartFile file;

            if("image".equals(folder)) {
                var request =  MediaRequest.builder()
                        //.payload(file.getBytes())
                        //.contentType(file.getContentType())
                        //.size(file.getSize())
                        .ordinal(ordinal)
                        .word(refOrdinal)
                        .rank(rank)
                        .build();
                 requests.add(request);
            }else{
                var request =  MediaRequest.builder()
                        //.payload("")
                        //.contentType(file.getContentType())
                        //.size(file.getSize())
                        .ordinal(ordinal)
                        .dialect(dialectOrdinal)
                        .content(refOrdinal)
                        .rank(rank)
                        .build();

                requests.add(request);
            }
        }
        return requests;
    }

    public static boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK;
    }

    public Sheet getByName(String name, String lang, int version) {
        try {
            String path = baseFolderPath + "/dictionary/" + lang + "_v" + version + ".xlsx";

            File file = new File(path);

            if (!file.exists()) {
                throw new FileNotFoundException("File not found: " + file.getAbsolutePath());
            }

            try (FileInputStream inputStream = new FileInputStream(file);
                 Workbook workbook = WorkbookFactory.create(inputStream)) {

                return workbook.getSheet(name);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int getNumeric(Row row, int column) {
        try {
            double ordinalVal = isCellEmpty(row.getCell(column))? -1: row.getCell(column).getNumericCellValue();
            int ordinal = (int) ordinalVal;
            return ordinal;
        } catch (Exception e) {
            return 0;
        }
    }

    public List<Integer> getNumericList(Row row, int column) {

        if (isRowEmpty(row) || isCellEmpty(row.getCell(column))) {
            return Collections.emptyList();
        }

        Cell cell = row.getCell(column);

        if (cell.getCellType() == CellType.NUMERIC || cell.getCellType() == CellType.FORMULA) {
            return Collections.singletonList((int) cell.getNumericCellValue());
        }

        if (cell.getCellType() == CellType.STRING) {
            String items = cell.getStringCellValue().trim();

            if (!StringUtils.hasText(items)) {
                return Collections.emptyList();
            }
            if (!items.matches("\\d+(\\s*\\|\\s*\\d+)*")) {
                throw new IllegalArgumentException(
                        "Invalid numeric list format: " + items);
            }

            return Arrays.stream(items.split("\\|"))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        }

        return Collections.emptyList();
    }

    public String getText(Row row,int column) {
        if(isCellEmpty(row.getCell(column))){
            return "";
        }
        row.getCell(column).setCellType(CellType.STRING);

        return  row.getCell(column).getStringCellValue();
    }

    public List<Integer[]> getReferences(Sheet sheet, int referenceCol) {
        List<Integer[]> references = new ArrayList<>();
        int rowIndex = 1;
        Row row = sheet.getRow(rowIndex);

        do {
            int ordinal = getNumeric(row, referenceCol);
            int rank = getNumeric(row, 9);

            references.add(new Integer[]{ordinal,rank});
            rowIndex++;
            row = sheet.getRow(rowIndex);
        }while(!isRowEmpty(row));

        return references;
    }

    public Map<Integer,Collection<Integer[]>> getReferenceMapping(Sheet sheet, int referenceCol) {
        Map<Integer,Collection<Integer[]>> references = new HashMap<>();
        int rowIndex = 1;
        Row row = sheet.getRow(rowIndex);

        do {
            Integer ordinal = getNumeric(row, 1);
            Integer wordOrdinal = getNumeric(row, 3);
            Integer rank = getNumeric(row, 9);
            if(!references.containsKey(ordinal)){
                references.put(ordinal,new ArrayList<>());
            }
            references.get(ordinal).add(new Integer[]{wordOrdinal,rank});
            rowIndex++;
            row = sheet.getRow(rowIndex);
        }while(!isRowEmpty(row));

        return references;
    }

    public Collection<Row> getReferredRows(Sheet sheet, Collection<Integer[]> references,Integer referredCol) {
        int rowIndex = 1;
        Row row = sheet.getRow(rowIndex);
        Collection<Row> rows = new ArrayList<>();

        while(!isRowEmpty(row)){
            int ordinal = getNumeric(row, referredCol);
            int rank = getNumeric(row, 12);

            for(Integer[] reference : references){
                if(reference[0].equals(ordinal) && reference[1].equals(rank)){
                    rows.add(row);
                }
            }
            rowIndex++;
            row = sheet.getRow(rowIndex);
        }
        return rows;
    }

    public byte[] decompress(byte[] compressed) throws IOException {

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (GZIPInputStream gzip =
                     new GZIPInputStream(
                             new ByteArrayInputStream(compressed))) {

            byte[] buffer = new byte[8192];
            int length;

            while ((length = gzip.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }
        }

        return output.toByteArray();
    }

    public byte[] compress(byte[] data) throws IOException {

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (GZIPOutputStream gzip =
                     new GZIPOutputStream(output)) {

            gzip.write(data);
        }

        return output.toByteArray();
    }

}