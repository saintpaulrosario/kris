package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class ExampleDto extends WordDto{
    private Collection<IdentifierDto> images;
    private Collection<IdentifierDto> translations;
    private Collection<IdentifierDto> definitions;
    private Collection<IdentifierDto> payloads;
}
