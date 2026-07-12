package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.entity.BaseIdentifier;

import java.util.List;

public interface WordDao extends BaseIdentifierDao {
    List<BaseIdentifierDao> getTexts();
    List<BaseIdentifierDao> getContents();
    List<BaseIdentifierDao> getPayloads();
    List<BaseIdentifierDao> getImages();

    //List<BaseIdentifierDao> getRoots();
}
