package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TranslationTextDto extends TextDto {
    private IdentifierDto translation;
    private Collection<IdentifierDto> contents;
}
