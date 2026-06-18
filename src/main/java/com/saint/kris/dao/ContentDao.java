package com.saint.kris.dao;

import com.saint.kris.model.Types;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface ContentDao extends BaseIdentityDao{
    String getPayload();
    //@Value("#{target.types}")
    List<String> getTypes();
    BaseIdentityDao getWord();
    //@Value("#{target.text}")
    BaseIdentityDao getText();
}
