package com.saint.kris.dao;

import com.saint.kris.entity.Type;

import java.util.Collection;
import java.util.List;

public interface WordDao extends IdentifierDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getContents();
    Collection<IdentifierDao> getImages();
    Collection<Type> getTypes();

    //List<BaseIdentifierDao> getRoots();
}
