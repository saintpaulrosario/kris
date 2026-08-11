package com.saint.kris.dao;

import com.saint.kris.dto.IdentifierDto;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Collection;
import java.util.UUID;

@Data
@RequiredArgsConstructor
public class WordTextDetailValue {
    private UUID value;
    private IdentifierDto trait;
    private Collection<UUID> images;
}
