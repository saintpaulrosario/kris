package com.saint.kris.dao;

import com.saint.kris.entity.BaseAudit;

import java.util.List;

public interface WordDao extends AuditBaseDao {
    String getSku();
    List<BaseIdentityDao> getTexts();
}
