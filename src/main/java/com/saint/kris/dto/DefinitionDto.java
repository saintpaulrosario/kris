package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class DefinitionDto extends WordDto {
    private IdentifierDto type;
    private IdentifierDto translation;
    private IdentifierDto example;
}
