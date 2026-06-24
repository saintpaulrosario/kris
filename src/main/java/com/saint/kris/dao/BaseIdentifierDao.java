package com.saint.kris.dao;

public interface BaseIdentifierDao extends AuditBaseDao {
    String getSku();
    Integer getOrdinal();
    Integer getRow();
}
