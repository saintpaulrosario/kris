package com.saint.kris.dao;

import java.util.List;

public interface ImageDao extends InstrumentDao {
    List<BaseIdentifierDao> getWords();
   // List<BaseIdentifierDao> getSounds();
}
