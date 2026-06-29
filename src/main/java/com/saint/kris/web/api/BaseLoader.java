package com.saint.kris.web.api;

import com.saint.kris.model.FileMultipartFile;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.web.request.ReferenceRequest;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;

//@ConditionalOnProperty(name = "data.loader.init", havingValue = "true")
public abstract class BaseLoader {

    @Value("${data.loader.base-folder-path}")
    private String baseFolderPath;

    public boolean isRowEmpty(Row row) {
        if (row == null || row.getRowNum() < 1) {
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

    private MultipartFile getFile(int ordinal, String folder) {
        try {
            String path = baseFolderPath;
            //String path = "/Users/moridjarakeita/Desktop/Moria/books/MARIEL/git/kodofola_media/";
            if (folder.equals("sound")) {
                path += "/sound/"+ ordinal +".mp3";
            } else if ("image".equals(folder)) {
                path += "/image/"+ ordinal +".png";
            }

            File file = new File(path);
            MultipartFile multipartFile = new FileMultipartFile(file, Files.probeContentType(file.toPath()));
            return multipartFile;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<MediaRequest> getMediaRequest(List<Integer> ordinals, Integer dialectOrdinal,
                                        Integer refOrdinal, Integer rank, String folder
    ){
        try {
            List<MediaRequest> requests = new ArrayList<>();
            for(Integer ordinal : ordinals){
                MultipartFile file = getFile(ordinal,folder);

                if("image".equals(folder)) {
                    var request =  MediaRequest.builder()
                            .payload(file.getBytes())
                            .contentType(file.getContentType())
                            .size(file.getSize())
                            .ordinal(ordinal)
                            .word(refOrdinal)
                            .rank(rank)
                            .build();
                     requests.add(request);
                }else{
                    var request =  MediaRequest.builder()
                            .payload(file.getBytes())
                            .contentType(file.getContentType())
                            .size(file.getSize())
                            .ordinal(ordinal)
                            .dialect(dialectOrdinal)
                            .content(refOrdinal)
                            .rank(rank)
                            .build();

                    requests.add(request);
                }
            }
            return requests;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK;
    }

    public Sheet getByName(String name,String lang,int version ) {
        try {
            String resource = baseFolderPath +"/dictionary_" + lang + "_" + "v" + version + ".xlsx";
            //ClassLoader classLoader = getClass().getClassLoader();
           // File file = new File(Objects.requireNonNull(classLoader.getResource(resource)).getFile());
            File file = new File(resource);

            FileInputStream inputStream = new FileInputStream(file);
            Workbook workbook = WorkbookFactory.create(inputStream);

            var sheet = workbook.getSheet(name);
            return sheet;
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
            return -1;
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

    public List<Integer> getReferences(Sheet sheet, int referenceCol) {
        List<Integer> references = new ArrayList<>();
        int rowIndex = 1;
        Row row = sheet.getRow(rowIndex);

        do {
            Integer ordinal = getNumeric(row, referenceCol);
            references.add(ordinal);
            rowIndex++;
            row = sheet.getRow(rowIndex);
        }while(!isRowEmpty(row));

        return references;
    }

    public List<Row> getReferredRows(Sheet sheet, List<Integer> references,Integer referredCol) {
        int rowIndex = 1;
        Row row = sheet.getRow(rowIndex);
        List<Row> rows = new ArrayList<>();

        while(!isRowEmpty(row)){
            int ordinal = getNumeric(row, referredCol);

            if(references.contains(ordinal)){
                rows.add(row);
            }
            rowIndex++;
            row = sheet.getRow(rowIndex);
        }
        return rows;
    }
}