package com.saint.kris.dao;

import java.util.UUID;

public interface BaseIdentifierDao extends AuditBaseDao {
    UUID getSku();
    Integer getOrdinal();
}
