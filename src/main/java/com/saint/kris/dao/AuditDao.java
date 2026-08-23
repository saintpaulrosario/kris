package com.saint.kris.dao;

import java.time.Instant;
import java.time.LocalDateTime;

public interface AuditDao {
    Instant getCreatedDate();
    Instant getLastModifiedDate();
    AccountDao getCreatedBy();
    AccountDao getLastModifiedBy();
    Integer getVersion();
}
