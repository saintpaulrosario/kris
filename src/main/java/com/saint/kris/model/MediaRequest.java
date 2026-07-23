package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class MediaRequest {
    private Integer rank;
    private Integer ordinal;
    private Integer row;
    private Integer word;
    private byte[] payload;
    private String fileName;
    private String contentType;
    private Long size;
    private String description;
    private Integer dialect;
    private Integer language;
    private Integer script;
    private Integer content;
    private List<String> tags;
    private String checkSum;
    private Integer wordRank;
    private Map<String,Object> metadata;
    // needed for redquest descripton
    //private final TextRequest textRequest;
}