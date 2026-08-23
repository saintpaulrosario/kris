package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class DefinitionDto extends WordDto {
    private Collection<IdentifierDto> traits;
    private Collection<IdentifierDto> types;
    private Collection<IdentifierDto> examples;
    private Collection<IdentifierDto> translations;
}
