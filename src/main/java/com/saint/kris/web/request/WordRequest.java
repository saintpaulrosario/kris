package com.saint.kris.web.request;

import lombok.Data;

@Data
public class WordRequest {
    private String name;
    private Integer index;
    private Integer version;
    private Integer row;
    private Integer ordinal;
    private Integer script;
    private Integer language;
    private Integer dialect;
    private Integer image;
    private Integer sound;
    private Integer word;
    private Integer example;
    private Integer definition;
    private Integer text;
    private Integer rank;
}
