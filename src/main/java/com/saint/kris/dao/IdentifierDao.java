package com.saint.kris.dao;

import org.springframework.data.web.ProjectedPayload;

import java.util.UUID;

@ProjectedPayload
public interface IdentifierDao extends AuditDao {
    UUID getSku();
    Integer getOrdinal();
    Integer getRow();
}
