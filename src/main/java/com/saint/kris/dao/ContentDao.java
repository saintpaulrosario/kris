package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

public interface ContentDao extends BaseIdentityDao{
    String getBody();
    ///BaseIdentityDao getText();
    TypesDto getType();

    @Value("#{target.word.sku}")
    String getWordSku();

    @Value("#{target.text.sku}")
     String getTextSku();
     @Value("#{target.text.ordinal}")
     Integer getTextOrdinal();
}
