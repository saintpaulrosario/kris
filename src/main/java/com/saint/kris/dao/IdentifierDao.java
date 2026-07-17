package com.saint.kris.dao;

import java.util.UUID;

public interface IdentifierDao extends AuditBaseDao {
    UUID getSku();
    Integer getOrdinal();
    String getType();
}
