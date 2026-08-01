package com.saint.kris.dao;

import java.util.Collection;

public interface TranslationTextDao extends TextDao{
    IdentifierDao getTranslation();
    Collection<IdentifierDao> getContents();
}
