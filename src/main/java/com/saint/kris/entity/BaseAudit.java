package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.security.core.AuthenticatedPrincipal;
import org.springframework.security.core.userdetails.User;

import java.time.Instant;

@EntityListeners(AuditingEntityListener.class)
@Setter
@ToString
@RequiredArgsConstructor
@SuperBuilder
@MappedSuperclass
@Getter
public class BaseAudit {
    //todo save datetime in utc
    @CreatedDate
    private Instant createdDate;

    @LastModifiedDate
    private Instant lastModifiedDate;

    @CreatedBy
    @JoinColumn(name = "created_by")
    private String createdBy;

    @LastModifiedBy
    @JoinColumn(name = "last_modified_by")
    private String lastModifiedBy;

    @Version
    private Integer version;
}
