package com.saint.kris.dao;

import java.util.List;

public interface TextDao extends IdentifierDao {

    IdentifierDao getWord();
    List<IdentifierDao> getContents();
    //List<BaseIdentifierDao> getElements();
    IdentifierDao getScript();
     String getText();
}
