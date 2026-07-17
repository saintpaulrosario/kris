package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;

public interface ExampleDao extends WordDao{
    //Collection<IdentifierDao> getWords();

    @JsonProperty("payloads")
    Collection<IdentifierDao> getPayloads();
}
