package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface ImageDao extends InstrumentDao {
    List<BaseIdentityDao> getWords();
    List<BaseIdentityDao> getSounds();
}
