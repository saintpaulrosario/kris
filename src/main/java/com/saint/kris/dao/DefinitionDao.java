package com.saint.kris.dao;

import java.util.Collection;

public interface DefinitionDao extends WordDao {
    Collection<IdentifierDao> getTraits();
    Collection<IdentifierDao> getTypes();
    Collection<IdentifierDao> getExamples();
    Collection<IdentifierDao> getTranslations();
}
