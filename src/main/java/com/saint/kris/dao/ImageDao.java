package com.saint.kris.dao;

import java.util.List;

public interface ImageDao extends InstrumentDao {
    List<IdentifierDao> getWords();
   // List<BaseIdentifierDao> getSounds();
}
