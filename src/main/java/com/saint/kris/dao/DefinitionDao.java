package com.saint.kris.dao;

public interface DefinitionDao extends WordDao {
    IdentifierDao getType();
    IdentifierDao getTranslation();
    IdentifierDao getExample();
}
