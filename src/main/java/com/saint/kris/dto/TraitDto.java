package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TraitDto extends  IdentifierDto {
    private IdentifierDto payload;
    private IdentifierDto dialect;
    private Collection<IdentifierDto> definitions;
}
