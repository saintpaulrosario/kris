package com.saint.kris.dao;

import java.util.Collection;

public interface LanguageDao extends WordDao {
    Collection<IdentifierDao> getScripts();
    Collection<IdentifierDao> getDialects();
}
