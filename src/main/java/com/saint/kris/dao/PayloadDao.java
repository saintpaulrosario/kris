package com.saint.kris.dao;

import java.util.Collection;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    IdentifierDao getContent();
    //IdentifierDao getRoot();
    Collection<IdentifierDao> getDialects();
    Collection<IdentifierDao> getTraits();
    Collection<Integer> getRows();
    //Collection<IdentifierDao> getExamples();
}
