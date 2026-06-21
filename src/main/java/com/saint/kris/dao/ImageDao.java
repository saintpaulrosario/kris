package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentity;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface ImageDao extends BaseIdentityDao {
    @Value("#{target.getPayloadAsString()}")
    String getPayload();
    String getContentType();
    long getSize();
    String getDescription();
    List<String> getTags();


    List<BaseIdentityDao> getWords();
    List<BaseIdentityDao> getSounds();
}
