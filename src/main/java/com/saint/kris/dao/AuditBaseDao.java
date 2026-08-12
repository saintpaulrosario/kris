package com.saint.kris.dao;

import java.time.LocalDateTime;

public interface AuditBaseDao {
    LocalDateTime getCreatedDate();
    LocalDateTime getLastModifiedDate();
    AccountDao getCreatedBy();
    AccountDao getLastModifiedBy();
    Integer getVersion();
}
