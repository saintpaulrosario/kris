package com.saint.kris.dao;

import com.saint.kris.dto.IdentifierDto;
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
public class WordDetailTextDao {
    private Collection<WordTextDetailValue> values;
    private IdentifierDto script;
    private IdentifierDto dialect;
    private IdentifierDto language;
    private Collection<IdentifierDto> sounds;
}
