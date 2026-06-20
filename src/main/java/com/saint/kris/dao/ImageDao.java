package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentity;

import java.util.List;

public interface ImageDao {
    byte[] getPayload();
    String getContentType();
    long getSize();
    List<BaseIdentity> getWords();
    List<BaseIdentity> getSounds();
}
