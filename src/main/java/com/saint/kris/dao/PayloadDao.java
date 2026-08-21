package com.saint.kris.dao;

import java.util.Collection;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    IdentifierDao getContent();
    //IdentifierDao getRoot();
    Collection<IdentifierDao> getDialects();
    Collection<IdentifierDao> getSounds();
    Collection<IdentifierDao> getTraits();
    //Collection<IdentifierDao> getExamples();
}
