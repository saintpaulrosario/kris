package com.saint.kris.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WordRequest {
    private String sheetName;
    private String refSheetName;
    private Integer sheetIndex;
    private String language;
    private Integer version;
    private Integer referenceCol;
    private Integer row;
    private Integer ordinal;
    private Integer script;
    private Integer lang;
    private Integer dialect;
    private Integer type;
    private Integer root;
    private Integer payload;
    private Integer rank;
}
