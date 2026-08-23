package com.saint.kris.dto;

import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
public class AuditDto {
    private Instant createdDate;
    private Instant lastModifiedDate;
    private Integer version;
    private AccountDto createdBy;
    private AccountDto lastModifiedBy;
}
