package com.saint.kris.dao;

import java.util.Collection;
import java.util.List;

public interface WordTextDao extends TextDao{
    IdentifierDao getWord();
    Collection<IdentifierDao> getContents();
}
