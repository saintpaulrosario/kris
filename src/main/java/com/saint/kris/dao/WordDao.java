package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentifier;

import java.util.List;

public interface WordDao extends BaseIdentifierDao {
    List<BaseIdentifierDao> getTexts();
    List<BaseIdentifierDao> getContents();
    List<BaseIdentifierDao> getImages();
    List<BaseIdentifierDao> getPayloads();
    //List<BaseIdentifierDao> getRoots();
}
