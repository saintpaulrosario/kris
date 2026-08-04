package com.saint.kris.dao;

import java.util.Collection;

public interface ScriptDao extends TranslationDao {
    Collection<IdentifierDao> getLanguages();
}
