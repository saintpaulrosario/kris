package com.saint.kris.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditDto {
    private LocalDateTime createdDate;
    private LocalDateTime  lastModifiedDate;
    private Integer version;
    private String createdBy;
    private String lastModifiedBy;
}
