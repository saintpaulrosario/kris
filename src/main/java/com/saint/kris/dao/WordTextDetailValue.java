package com.saint.kris.dao;

import com.saint.kris.dto.IdentifierDto;
import lombok.*;

import java.util.Collection;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WordTextDetailValue {
    private IdentifierDto text;
    private IdentifierDto trait;
    private Collection<IdentifierDto> dialects;
    private IdentifierDto language;
    private Collection<IdentifierDto> sounds;
}
