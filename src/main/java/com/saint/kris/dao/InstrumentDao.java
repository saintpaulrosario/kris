package com.saint.kris.dao;

import java.util.List;

public interface InstrumentDao extends BaseIdentityDao {
    byte[] getPayload();
    String getContentType();
    long getSize();
    String getDescription();
    List<String> getTags();
}
