package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@RequiredArgsConstructor
public class ScriptDto extends WordDto{

    @JsonProperty(index = 2)
    private Collection<IdentifierDto> languages;

    @JsonProperty(index = 1)
    private Collection<IdentifierDto> texts;
}
