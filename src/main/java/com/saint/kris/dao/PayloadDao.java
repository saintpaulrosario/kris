package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentifier;
import com.saint.kris.entity.Example;

import java.util.Collection;

public interface PayloadDao extends BaseIdentifierDao{
    Integer getRow();
    String getValue();
    Integer getRank();
    BaseIdentifierDao getWord();
    BaseIdentifierDao getRoot();
    BaseIdentifierDao getScript();
    BaseIdentifierDao getLanguage();
    BaseIdentifierDao getDialect();
    BaseIdentifierDao getText();
    BaseIdentifierDao getContent();
    Collection<BaseIdentifierDao> getSounds();
    Collection<BaseIdentifierDao> getExamples();
}
