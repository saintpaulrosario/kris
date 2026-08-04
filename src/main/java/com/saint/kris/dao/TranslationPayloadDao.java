package com.saint.kris.dao;

import java.util.Collection;

public interface TranslationPayloadDao extends PayloadDao{
    IdentifierDao getContent();
    Collection<IdentifierDao> getTraits();
}
