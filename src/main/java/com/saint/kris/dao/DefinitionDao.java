package com.saint.kris.dao;

import java.util.Collection;

public interface DefinitionDao extends TranslationDao {
    Collection<IdentifierDao> getWords();
}
