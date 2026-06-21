package com.saint.kris.dao;

import java.util.List;

public interface SoundDao extends BaseIdentityDao{
    byte[] getPayload();
    String getContentType();
    long getSize();
    String getDescription();
    List<String> getTags();

    List<BaseIdentityDao> getContents();
    List<BaseIdentityDao> getImages();
}
