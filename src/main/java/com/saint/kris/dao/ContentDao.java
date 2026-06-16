package com.saint.kris.dao;

import com.saint.kris.model.Types;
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
     String getTextOrdinal();
}
