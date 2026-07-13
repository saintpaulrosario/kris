package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.saint.kris.entity.BaseIdentifier;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface WordDao extends BaseIdentifierDao {
    List<BaseIdentifierDao> getTexts();
    List<BaseIdentifierDao> getContents();

    @JsonProperty("payloads")
    List<BaseIdentifierDao> getWordPayloads();

    List<BaseIdentifierDao> getImages();

    //List<BaseIdentifierDao> getRoots();
}
