package com.saint.kris.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.UUID;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class DetailDto {
    private UUID word;
    private Collection<AttributeDto> attributes;
    private Collection<IdentifierDto> images;
}
