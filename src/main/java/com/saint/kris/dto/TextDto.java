package com.saint.kris.dto;

import com.saint.kris.entity.Content;
import com.saint.kris.model.Types;
import lombok.Data;

import java.util.List;

@Data
public class TextDto extends BaseIdentityDto{
    private List<Types> types;
    private List<Content> contents;
    private WordDto word;
}
