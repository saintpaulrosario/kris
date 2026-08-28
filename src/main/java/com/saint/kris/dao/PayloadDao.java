package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.Collection;
import java.util.Locale;

public interface PayloadDao extends IdentifierDao {
    String getValue();
    String getCheckSum();
    IdentifierDao getContent();
    //IdentifierDao getRoot();
    IdentifierDao getLanguage();
    Collection<IdentifierDao> getDialects();
    Collection<IdentifierDao> getTraits();
    Collection<IdentifierDao> getTypes();
    Collection<Integer> getRows();
    //Collection<IdentifierDao> getExamples();


    default String getNormalizedValue() {
        return getValue().trim().toUpperCase(Locale.ROOT);
    }
}
