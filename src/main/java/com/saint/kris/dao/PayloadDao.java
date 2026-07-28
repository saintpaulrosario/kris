package com.saint.kris.dao;

import java.util.Collection;
import java.util.List;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    Integer getRank();
    IdentifierDao getWord();
    //IdentifierDao getRoot();
    IdentifierDao getScript();
    Collection<IdentifierDao> getLanguages();
    Collection<IdentifierDao> getDialects();
    IdentifierDao getText();
    IdentifierDao getContent();
    Collection<IdentifierDao> getSounds();
    Collection<IdentifierDao> getExamples();
}
