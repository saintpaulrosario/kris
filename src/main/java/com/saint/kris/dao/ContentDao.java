package com.saint.kris.dao;

import com.saint.kris.model.Types;

public interface ContentDao extends BaseIdentityDao{
    String getBody();
    BaseIdentityDao getText();
    TypesDto getType();
}
