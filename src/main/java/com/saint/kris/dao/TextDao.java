package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends BaseIdentifierDao {
    BaseIdentifierDao getWord();
    List<BaseIdentifierDao> getContents();
    List<TypesDao> getTypes();
    List<BaseIdentifierDao> getScripts();
    List<BaseIdentifierDao> getLanguages();
    List<BaseIdentifierDao> getDialects();
    //LanguageDao getLanguage();
}
