package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface TextDao extends BaseIdentityDao {
    BaseIdentityDao getWord();
    List<BaseIdentityDao> getContents();
    List<TypesDto> getTypes();
    //LanguageDao getLanguage();
}
