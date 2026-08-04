package com.saint.kris.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@RequiredArgsConstructor
public class ScriptDto extends TranslationDto{
    private Collection<IdentifierDto> languages;
}
