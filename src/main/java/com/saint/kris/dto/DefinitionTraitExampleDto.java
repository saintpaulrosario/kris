package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DefinitionTraitExampleDto extends IdentifierDto{
    private Collection<IdentifierDto> examples;
    private Collection<IdentifierDto> audios;
}
