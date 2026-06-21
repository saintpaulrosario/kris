package com.saint.kris.dao;

import com.saint.kris.entity.BaseAudit;
import com.saint.kris.entity.BaseIdentity;

import java.util.List;

public interface WordDao extends BaseIdentityDao {
    List<BaseIdentityDao> getTexts();
    List<BaseIdentityDao> getContents();
    List<BaseIdentityDao> getImages();
}
