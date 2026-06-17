package com.saint.kris.web.api;

import com.saint.kris.model.FileMultipartFile;
import org.apache.poi.ss.usermodel.*;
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

    public MultipartFile getFile(int ordinal, int type) {
        try {
            String path = "/Users/moridjarakeita/Desktop/Moria/books/MARIEL/git/kodofola_media/";
            if (type == 14) {
                path += "sound/"+ ordinal +".mp3";
            } else if (type == 9) {
                path += "image/"+ ordinal +".jpg";
            }

            File file = new File(path);
            MultipartFile multipartFile = new FileMultipartFile(file, Files.probeContentType(file.toPath()));
            return multipartFile;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK
                || (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty());
    }

    public Sheet getByName(String name,String lang,int version ) {
        try {
            String resource = "templates/dictionary_" + lang + "_" + "v" + version + ".xlsx";
            ClassLoader classLoader = getClass().getClassLoader();
            File file = new File(Objects.requireNonNull(classLoader.getResource(resource)).getFile());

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

    public List<Integer> getLanguage(Row row, int column) {
        row.getCell(column).setCellType(CellType.STRING);
        String types = getText(row, column).trim();

        if (StringUtils.hasText(types)) {
            return Arrays.stream(types.split("\\|"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        }

        return new ArrayList<>();
    }

    public Set<Integer> getTypes(Row row, int column) {
        row.getCell(column).setCellType(CellType.STRING);
        String types = getText(row, column).trim();

        if (StringUtils.hasText(types)) {
            return Arrays.stream(types.split("\\|"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toSet());
        }

        return new HashSet<>();
    }

    public String getText(Row row,int column) {
        if(isCellEmpty(row.getCell(column))){
            return "";
        }
        row.getCell(column).setCellType(CellType.STRING);

        return  row.getCell(column).getStringCellValue();
    }
}