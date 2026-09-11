package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.model.NumberSystem;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

@Slf4j
@Getter
@RequiredArgsConstructor
//@ConditionalOnProperty(name = "data.loader.init", havingValue = "true")
public abstract class BaseApi {
    private final NumericalConverter numericalConverter;
    private final ObjectMapper objectMapper;

    @Value("${data.loader.search-api}")
    private String baseFolderPath;

    @Value("${data.loader.secret}")
    private String secret;

    @Value("${data.loader.git}")
    private boolean git;

    @Autowired
    private RestTemplate restTemplate;

    public String getExtension(File file){
        String fileName =  FileUtils.getFile(file).getName();
        int index = fileName.lastIndexOf(".");
        String extension = fileName.substring(index);
        return extension;
    }


//    public
//
//    public ApiResult<Object> getApiResult(Object dto) {
//        Object payload =  modelMapper.map(
//                dto,
//                new TypeToken<Object>() {}.getType()
//        );
//
//        return ApiResult.<Object>builder()
//                .success(true)
//                .payload(payload)
//                .build();
//    }


    public boolean isRowEmpty(Row row) {
        if (row == null || row.getRowNum() < 1 || row.getCell(0) == null) {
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

    public String getFileFromGit(String identifier, String folder) {
        try {
            ResponseEntity<List> response =
                    restTemplate.getForEntity(baseFolderPath, List.class);

            List<Map<String, String>> folders = response.getBody();

            String gitUrl = folders.stream()
                    .filter(f -> f.get("name").equals(folder))
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException("Folder not found: " + folder))
                    .get("git_url");


            String regex =
                    "^" + Pattern.quote(identifier) + "\\..+$";


            // Get git tree
            ResponseEntity<Map> treeResponse =
                    restTemplate.getForEntity(gitUrl, Map.class);

            Map<String, Object> treeMap =
                    treeResponse.getBody();


            List<Map<String, String>> tree =
                    (List<Map<String, String>>) treeMap.get("tree");


            Map<String, String> fileMapping =
                    tree.stream()
                            .filter(f ->
                                    f.get("path").matches(regex))
                            .findFirst()
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "File not found: " + identifier));


            String blobUrl =
                    fileMapping.get("url");


            // Get blob
            ResponseEntity<Map> blobResponse =
                    restTemplate.getForEntity(
                            blobUrl,
                            Map.class
                    );


            String content =
                    blobResponse.getBody()
                            .get("content")
                            .toString();


           return content;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] getPayload(int ordinal, String folderName) {

        try {
            log.info(
                    "Getting file for ordinal {} in folder {}",
                    ordinal,
                    folderName
            );

            if (git) {

                String data = getFileFromGit(
                        String.valueOf(ordinal),
                        folderName
                );
               return data.getBytes(StandardCharsets.UTF_8);
            } else {

                String path =
                        baseFolderPath +
                                ("sound".equals(folderName)
                                        ? "/sound"
                                        : "/image");

                File folder = new File(path);

                if (!folder.isDirectory() || !folder.canRead()) {
                    return null;
                }

                File[] files =
                        folder.listFiles(
                                (dir, name) ->
                                        name.startsWith(ordinal + ".")
                        );

                if (files == null || files.length == 0) {
                    return null;
                }
                return Files.readAllBytes(
                        files[0].toPath());

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK;
    }

    public Sheet getByName(String name, String language, int version) {
        try {
            String path = language + "_v" + version;
            if (git) {
                String data =
                        getFileFromGit(path, "dictionary");
                byte[] content =  org.apache.commons.codec.binary.Base64.decodeBase64(data);


                try (InputStream inputStream =
                             new ByteArrayInputStream(content)) {

                   Workbook workbook = WorkbookFactory.create(inputStream);
                   return workbook.getSheet(name);
                }

            } else {

                 path =
                        baseFolderPath +
                                "/dictionary/local/" +
                                path +
                                ".xlsx";

                File file = new File(path);

                if (!file.exists()) {
                    throw new FileNotFoundException(
                            "File not found: " + file.getAbsolutePath()
                    );
                }

                try (FileInputStream inputStream =
                             new FileInputStream(file)) {

                  Workbook  workbook = WorkbookFactory.create(inputStream);
                  return workbook.getSheet(name);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Integer getNumeric(Row row, Integer column) {
        Cell cell = row.getCell(column);
        return (int) cell.getNumericCellValue();
    }

    public Integer getNumeric(Row row, Integer column,Map<String,Integer> converter,NumberSystem numberSystem) {
        Cell cell = row.getCell(column);
        if(!ObjectUtils.isEmpty(converter)){
            String value = cell.getStringCellValue();
            return convert(converter,value,numberSystem);
        }
        return (int) cell.getNumericCellValue();
    }

    public Integer convert(
            Map<String, Integer> converter,
            String number,
            NumberSystem type
    ) {
        int result = 0;

        for (char element : number.toCharArray()) {
            int value = converter.get(String.valueOf(element));

            if (type == NumberSystem.POSITIONAL) {
                result = result * 10 + value;
            } else {
                result += value;
            }
        }

        return result;
    }

    public Integer getOptionalNumeric(Row row, Integer column,Map<String,Integer> converter, NumberSystem numberSystem){
        try {
            return getNumeric(row,column,converter,numberSystem);
        } catch (Exception e) {
            return null;
        }
    }


    public String getText(Row row,int column) {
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
            Integer rank = -1;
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


            for(Integer[] reference : references){
                if(reference[0].equals(ordinal)){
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


    public String getWordUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getWordTextUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/text/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getWordContentUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/content/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getWordPayloadUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/payload/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getWordTraitUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/trait/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }


    public String getTranslationUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/translation/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }


    public String getTranslationTextUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/translation/text/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getTranslationContentUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/translation/content/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getTranslationPayloadUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/translation/payload/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getTranslationTraitUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/translation/trait/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getTranslationWordTraitUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/trait/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getScriptUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/script/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getScriptTextUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/script/text/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getScriptContentUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/script/content/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getScriptPayloadUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/script/payload/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getScriptTraitUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/script/trait/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getLanguageUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/language/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getLanguageTextUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/language/text/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getLanguageContentUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/language/content/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getLanguagePayloadUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/language/payload/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDialectUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/dialect/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDialectPayloadUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/dialect/payload{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDialectTextUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/dialect/text/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDialectContentUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/dialect/content/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDefinitionUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/definition/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDefinitionTextUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/definition/text/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDefinitionContentUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/definition/content/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDefinitionPayloadUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/definition/payload/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getDefinitionTraitUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/definition/trait/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }


    public String getExamplePayloadUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/example/payload/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getExampleTextUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/example/text/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getExampleContentUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/example/content/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getExampleTraitUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/example/trait/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getExampleUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/example/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getImageUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/image/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getAudioUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/audio/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

    public String getMediumUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/medium/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

}