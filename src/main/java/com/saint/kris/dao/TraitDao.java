package com.saint.kris.dao;

import java.util.Collection;

public interface TraitDao extends IdentifierDao {
    IdentifierDao getPayload();
    IdentifierDao getDialect();
    IdentifierDao getLanguage();
    IdentifierDao getType();
    Collection<IdentifierDao> getAudios();
    Integer getRow();
}
