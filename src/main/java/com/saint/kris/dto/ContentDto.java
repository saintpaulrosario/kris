package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class ContentDto extends IdentifierDto {
    private IdentifierDto text;
    private Collection<IdentifierDto> languages;
    private Collection<IdentifierDto> payloads;
}
