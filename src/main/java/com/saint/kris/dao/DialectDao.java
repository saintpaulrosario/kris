package com.saint.kris.dao;

import com.saint.kris.dto.IdentifierDto;

import java.util.Collection;

public interface DialectDao extends TranslationDao {
    Collection<IdentifierDto> getLanguages();
    Collection<IdentifierDto> getScripts();
}
