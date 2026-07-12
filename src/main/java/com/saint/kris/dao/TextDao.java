package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends BaseIdentifierDao {

    BaseIdentifierDao getWord();
    List<BaseIdentifierDao> getContents();
    //List<BaseIdentifierDao> getElements();
    BaseIdentifierDao getScript();
}
