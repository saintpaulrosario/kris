package com.saint.kris.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditBaseDto {
    private LocalDateTime createdDate;
    private LocalDateTime  lastModifiedDate;
    private LocalDateTime  createdBy;
    private String lastModifiedBy;
    private Integer version;
}
