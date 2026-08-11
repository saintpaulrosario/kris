package com.saint.kris.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WordAttributeDto {
    private IdentifierDto text;
    private IdentifierDto script;
    private IdentifierDto dialect;
    private IdentifierDto language;
    private IdentifierDto trait;

    @Builder.Default
    private Collection<IdentifierDto> sounds = new ArrayList<>();
}
