package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class WordPayloadDto extends PayloadDto{
    private Collection <IdentifierDto> contents;
    private Collection <IdentifierDto> traits;
}
