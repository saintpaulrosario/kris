package com.saint.kris.dao;

import java.util.Collection;

public interface LanguageDao extends TranslationDao {
    Collection<IdentifierDao> getScripts();
    Collection<IdentifierDao> getDialects();
}
