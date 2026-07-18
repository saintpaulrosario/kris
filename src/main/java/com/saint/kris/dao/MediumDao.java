package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface MediumDao extends IdentifierDao {
    @Value("#{target.getPayloadAsString()}")
    String getPayload();
    String getContentType();
    long getSize();
    String getDescription();
    List<String> getTags();
}
