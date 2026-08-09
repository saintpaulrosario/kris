package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class ImageDto extends MediumDto{
    private Collection<IdentifierDto> words;
}
