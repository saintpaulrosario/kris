package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Collection;

public interface ContentDao extends IdentifierDao {
    Collection<IdentifierDao> getPayloads();
    Collection<IdentifierDao> getLanguages();
}
