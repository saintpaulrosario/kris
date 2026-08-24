package com.saint.kris.dao;

import java.util.Collection;

public interface DefinitionDao extends WordDao {
    IdentifierDao getType();
    Collection<IdentifierDao> getTranslations();
}
