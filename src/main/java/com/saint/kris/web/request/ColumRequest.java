package com.saint.kris.web.request;

import lombok.Data;

@Data
public class ColumRequest {
    private Integer name;
    private String language;
    private Integer row;
    private KeyValuePair ordinal;
    private KeyValuePair word;
    private Integer script;
    private Integer dialect;
    private Integer type;
    private Integer root;
    private KeyValuePair payload;
}
