package com.saint.kris.dao;

import java.util.Collection;

public interface TranslationContentDao extends ContentDao{
    IdentifierDao getText();
    Collection<IdentifierDao> getPayloads();
}
