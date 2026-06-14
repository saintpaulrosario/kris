package com.saint.kris.web.response;

import jakarta.persistence.Version;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.ZonedDateTime;

@Data
public class BaseResponse {
    private String id;
    private ZonedDateTime createdDate;
    private ZonedDateTime lastModifiedDate;
    private ZonedDateTime createdBy;
    private Long version;
}
