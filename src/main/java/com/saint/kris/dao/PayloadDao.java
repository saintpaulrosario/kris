package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Collection;
import java.util.List;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    IdentifierDao getScript();
    IdentifierDao getContent();
    //IdentifierDao getRoot();
    Collection<IdentifierDao> getDialects();
    Collection<IdentifierDao> getSounds();
    //Collection<IdentifierDao> getExamples();
}
