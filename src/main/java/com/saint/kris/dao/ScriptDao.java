package com.saint.kris.dao;

import java.util.Collection;

public interface ScriptDao extends WordDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getLanguages();
}
