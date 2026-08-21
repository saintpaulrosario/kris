package com.saint.kris.dao;

import java.util.Collection;

public interface ExampleDao extends WordDao {
    Collection<IdentifierDao> getTranslations();
    Collection<IdentifierDao> getDefinitions();
    //Collection<IdentifierDao> getVideos();
    Collection<IdentifierDao> getPayloads();
}
