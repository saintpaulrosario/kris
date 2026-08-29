package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WordMetadata {
    private Integer row;
    private Integer ordinal;
    private Integer rank;
    private Integer script;
    private Integer language;
    private Integer dialect;
//    private Integer word;
//    private Integer example;
//    private Integer definition;
    private Integer image;
    private Integer sound;
    private String text;
}
