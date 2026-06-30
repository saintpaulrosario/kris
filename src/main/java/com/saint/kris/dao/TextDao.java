package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends BaseIdentifierDao {
    List<BaseIdentifierDao> getWords();
    List<BaseIdentifierDao> getContents();
    List<BaseIdentifierDao> getElements();
    BaseIdentifierDao getScript();
    //LanguageDao getLanguage();
}
