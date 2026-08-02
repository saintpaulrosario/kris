package com.saint.kris.dao;

import java.util.Collection;

public interface TranslationPayloadDao extends PayloadDao{
    Collection<IdentifierDao> getContents();
    Collection<IdentifierDao> getTraits();
}
