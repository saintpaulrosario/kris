package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MediaRequest {
    private Integer row;
    private Integer ordinal;
    private byte[] payload;
    private String fileName;
    private String contentType;
    private Long size;
    // langause and so on
    private String description;
    //private Integer translation;
    //private Integer language;
    private List<Integer> sounds;
    private Integer image;
    private List<Integer> words;
    private List<String> tags;
    // needed for redquest descripton
    //private final TextRequest textRequest;
}