package com.saint.kris.dao;

import java.util.Collection;

public interface ContentDao extends IdentifierDao {

    Collection<IdentifierDao> getPayloads();

    IdentifierDao getWord();
    IdentifierDao getScript();

    IdentifierDao getLanguage();

    IdentifierDao getText();

}
