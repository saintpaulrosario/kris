package com.saint.kris.dao;

import java.time.LocalDateTime;

public interface AuditBaseDao {
    LocalDateTime getCreatedDate();
    LocalDateTime getLastModifiedDate();
    String getCreatedBy();
    String getLastModifiedBy();
    Integer getVersion();
}
