package com.saint.kris.dao;

public interface TextDao extends IdentifierDao {
    //List<BaseIdentifierDao> getElements();
    IdentifierDao getScript();
    IdentifierDao getWord();
}
