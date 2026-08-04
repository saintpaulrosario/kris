package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TranslationContentDto extends ContentDto{
    private IdentifierDto text;
    private Collection<IdentifierDto> payloads;
}
