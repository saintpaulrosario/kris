package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface MediumDao extends IdentifierDao {
    @Value("#{target.getContentAsString()}")
    String getContent();
    long getSize();

    @Value("'base64'")
    String getEncoding();
}
