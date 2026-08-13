package com.saint.kris.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@RequiredArgsConstructor
public class ScriptDto extends WordDto{
    private Collection<IdentifierDto> languages;
    private Collection<IdentifierDto> texts;
}
