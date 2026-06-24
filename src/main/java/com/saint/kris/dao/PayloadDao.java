package com.saint.kris.dao;

import com.saint.kris.entity.BaseIdentifier;

public interface PayloadDao extends BaseIdentifierDao{
    String getValue();
    Integer getRank();
}
