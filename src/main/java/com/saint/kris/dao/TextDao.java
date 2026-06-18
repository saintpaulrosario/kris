package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends BaseIdentityDao {
    BaseIdentityDao getWord();
    List<BaseIdentityDao> getContents();
    List<TypesDao> getTypes();
    //LanguageDao getLanguage();
}
