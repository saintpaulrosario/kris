package com.saint.kris.dao;

import java.util.Collection;

public interface ContentDao extends BaseIdentifierDao {

    Collection<BaseIdentifierDao> getPayloads();

    BaseIdentifierDao getWord();
    BaseIdentifierDao getScript();

    BaseIdentifierDao getLanguage();

    BaseIdentifierDao getText();

}
