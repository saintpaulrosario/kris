package com.saint.kris.dao;

import java.util.List;

public interface WordDao extends IdentifierDao {
    List<IdentifierDao> getTexts();
    List<IdentifierDao> getContents();
    List<IdentifierDao> getImages();

    //List<BaseIdentifierDao> getRoots();
}
