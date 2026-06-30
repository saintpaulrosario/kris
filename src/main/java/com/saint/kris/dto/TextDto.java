package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.entity.Content;
import com.saint.kris.model.Types;
import lombok.Data;

import java.util.List;

@Data
public class TextDto extends BaseIdentityDto{
    private List<Types> types;
    private List<Content> contents;
    private List<BaseIdentityDto> words;
    //private String language;
}
