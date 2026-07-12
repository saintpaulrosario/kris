package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Collection;

public interface ExampleDao extends WordDao{
    Collection<BaseIdentifierDao> getWords();
}
