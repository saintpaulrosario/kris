package com.saint.kris.dao;

import java.util.List;

public interface WordDao extends BaseIdentityDao {
    List<BaseIdentityDao> getTexts();
}
