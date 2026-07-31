package com.saint.kris.dao;

import java.util.Collection;
import java.util.List;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    Integer getRank();
    //IdentifierDao getRoot();
    Collection<IdentifierDao> getDialects();
    IdentifierDao getContents();
    //Collection<IdentifierDao> getSounds();
    //Collection<IdentifierDao> getExamples();
}
