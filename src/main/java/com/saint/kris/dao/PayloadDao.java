package com.saint.kris.dao;

import java.util.Collection;

public interface PayloadDao extends IdentifierDao {
    Integer getRow();
    String getValue();
    Integer getRank();
    IdentifierDao getWord();
    IdentifierDao getRoot();
    IdentifierDao getScript();
    IdentifierDao getLanguage();
    IdentifierDao getDialect();
    IdentifierDao getText();
    IdentifierDao getContent();
    Collection<IdentifierDao> getSounds();
    Collection<IdentifierDao> getExamples();
}
