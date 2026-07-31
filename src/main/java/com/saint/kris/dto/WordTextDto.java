package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class WordTextDto extends TextDto {
    private IdentifierDto word;
    private Collection<IdentifierDto> contents;
}
