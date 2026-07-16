package com.saint.kris.dao;

import com.saint.kris.entity.Type;
import com.saint.kris.model.Types;

import java.util.Collection;
import java.util.List;

public interface WordDao extends IdentifierDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getContents();
    Collection<IdentifierDao> getImages();
    Collection<Types> getMaya();
    String getType();

    //List<BaseIdentifierDao> getRoots();
}
