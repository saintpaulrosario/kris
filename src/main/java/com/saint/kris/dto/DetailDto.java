package com.saint.kris.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class DetailDto {
    private WordDto word;

    @Builder.Default
    private Collection<AttributeDto> attributes  = new ArrayList<>();

    @Builder.Default
    private Collection<IdentifierDto> images = new ArrayList<>();
}
