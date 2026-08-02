package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Collection;

public interface TranslationContentDao extends ContentDao{
    IdentifierDao getText();
    Collection<IdentifierDao> getPayloads();
}
