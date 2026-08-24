package com.saint.kris.dao;

import java.util.Collection;

public interface ExampleDao extends WordDao {

    IdentifierDao getType();
    Collection<IdentifierDao> getDefinitions();

    Collection<IdentifierDao> getImages();
}
