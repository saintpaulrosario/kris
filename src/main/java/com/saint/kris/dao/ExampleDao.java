package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;

import java.util.Collection;

public interface ExampleDao extends WordDao{
    Collection<BaseIdentifierDao> getWords();

    @JsonProperty("payloads")
    Collection<BaseIdentifierDao> getExamplePayloads();
}
