package com.saint.kris.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditDto {
    private LocalDateTime createdDate;
    private LocalDateTime  lastModifiedDate;
    private Integer version;
    private AccountDto createdBy;
    private AccountDto lastModifiedBy;
}
