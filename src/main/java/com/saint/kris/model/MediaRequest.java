package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MediaRequest {
    private Integer rank;
    private Integer ordinal;
    private Integer target;
    private byte[] payload;
    private String fileName;
    private String contentType;
    private Long size;
    private String description;
    private Integer dialect;
    private Integer language;
    private Integer script;
    private Integer image;
    private Integer content;
    private List<String> tags;
    // needed for redquest descripton
    //private final TextRequest textRequest;
}