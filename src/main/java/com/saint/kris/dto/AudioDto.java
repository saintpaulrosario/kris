package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class AudioDto extends MediumDto {
    private Collection<IdentifierDto> dialects;
    private Collection<IdentifierDto> payloads;
}
