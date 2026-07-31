package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class WordContentDto  extends ContentDto{
    private IdentifierDto text;
    private Collection<IdentifierDto> payloads;
}
