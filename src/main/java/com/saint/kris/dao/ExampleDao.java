package com.saint.kris.dao;

import java.util.Collection;

public interface ExampleDao extends TranslationDao {
    Collection<IdentifierDao> getWords();
    Collection<IdentifierDao> getVideos();
    Collection<IdentifierDao> getPayloads();
}
