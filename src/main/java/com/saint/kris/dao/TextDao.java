package com.saint.kris.dao;

import java.util.Collection;

public interface TextDao extends IdentifierDao {
    IdentifierDao getScript();
    IdentifierDao getWord();
    Collection<IdentifierDao> getContents();
    Collection<Integer> getRows();
}
