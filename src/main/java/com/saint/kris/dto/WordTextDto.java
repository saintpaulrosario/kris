package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class WordTextDto extends TextDto {
    private IdentifierDto word;
    private Collection<IdentifierDto> contents;
}
