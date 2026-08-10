package com.saint.kris.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class WordDetailDao {
    private IdentifierDao word;
    private Collection<IdentifierDao> images;
    private Collection<WordAttributeDao> attributes;
}
