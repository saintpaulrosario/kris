package com.saint.kris.web.request;

import lombok.Data;

@Data
public class WordRequest {
    private String sheetName;
    private Integer sheetIndex;
    private Integer version;
    private Integer row;
    private Integer ordinal;
    private Integer script;
    private Integer language;
    private Integer dialect;
    private Integer payload;
    private Integer rank;
}
