package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
public class AuditDto {

    //@JsonProperty(index = 2)
    private Instant createdDate;

   // @JsonProperty(index = 4)
    private Instant lastModifiedDate;

    //@JsonProperty(index = 0)
    private Integer version;

   // @JsonProperty(index = 1)
    private AccountDto createdBy;

   // @JsonProperty(index = 3)
    private AccountDto lastModifiedBy;
}
