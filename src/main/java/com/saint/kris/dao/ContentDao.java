package com.saint.kris.dao;

import java.util.List;

public interface ContentDao extends BaseIdentifierDao {
    String getPayload();
    BaseIdentifierDao getText();
    BaseIdentifierDao getScript();
    List<BaseIdentifierDao> getElements();
    List<BaseIdentifierDao> getLanguages();
    List<BaseIdentifierDao> getDialects();
    List<BaseIdentifierDao> getWords();
    List<BaseIdentifierDao> getSounds();
    List<BaseIdentifierDao> getExamples();
    BaseIdentifierDao getRoot();
}
