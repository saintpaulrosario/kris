package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends BaseIdentityDao {
    BaseIdentityDao getWord();
    List<BaseIdentityDao> getContents();
    List<TypesDao> getTypes();
    List<BaseIdentityDao> getScripts();
    List<BaseIdentityDao> getLanguages();
    List<BaseIdentityDao> getDialects();
    //LanguageDao getLanguage();
}
