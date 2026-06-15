package com.saint.kris.dao;

import java.sql.Types;
import java.util.List;

public interface TextDao extends BaseIdentityDao{
    BaseIdentityDao getWord();
    List<BaseIdentityDao> getContents();
    List<Types> getTypes();
}
