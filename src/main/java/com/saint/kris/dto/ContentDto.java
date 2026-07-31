package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class ContentDto extends IdentifierDto {
    private Collection<IdentifierDto> languages;
}
