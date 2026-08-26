package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@RequiredArgsConstructor
public class ScriptDto extends WordDto{

    //@JsonProperty(index = 6)
    private Collection<IdentifierDto> languages;

   // @JsonProperty(index = 7)
    private Collection<IdentifierDto> texts;
}
