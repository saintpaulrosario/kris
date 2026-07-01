package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentifier;

import java.util.Collection;

public interface PayloadDao extends BaseIdentifierDao{
    Integer getRow();
    String getValue();
    Integer getRank();
    BaseIdentifier getWord();
    BaseIdentifier getRoot();
    BaseIdentifier getScript();
    BaseIdentifier getLanguage();
    BaseIdentifier getDialect();
    BaseIdentifier getText();
    BaseIdentifier getContent();
    Collection<BaseIdentifier> getSounds();
}
