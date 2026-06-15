package com.saint.kris.dao;

public interface BaseIdentityDao extends AuditBaseDao {
    String getSku();
    Integer getOrdinal();
    Integer getRow();
}
