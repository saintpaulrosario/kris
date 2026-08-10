package com.saint.kris.dao;

import com.saint.kris.dto.IdentifierDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;


@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class AttributeDao {
    private IdentifierDao text;
    private IdentifierDao script;
    private IdentifierDao dialect;
    private IdentifierDao language;
    private IdentifierDao trait;
    private Collection<IdentifierDao> sounds;
}
