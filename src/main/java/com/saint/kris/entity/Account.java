package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "account", indexes = {
        @Index(name = "idx_account_id", columnList = "id"),
        @Index(name = "idx_account_sku", columnList = "sku"),
        @Index(name = "idx_account_email", columnList = "email"),
        @Index(name = "idx_account_phone", columnList = "phone"),
        @Index(name = "idx_account_accountexpired", columnList = "account_expired")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_account_id", columnNames = {"id"}),
        @UniqueConstraint(name = "uc_account_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_account_email", columnNames = {"email"}),
})
@ToString
@NoArgsConstructor
@Getter
@Setter
@Builder
@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
public class Account implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    @Column(nullable = false, unique = true, updatable = false, name = "sku")
    private UUID sku;

    @ToString.Exclude
    @Column(unique = true, name = "secret", nullable = false)
    private String secret;

    @Column(nullable = false, unique = true, name = "email")
    private String email;

    @Column(name = "phone", unique = false)
    private String phone;

    // ✅ database defaults for booleans
    @Column(name = "account_expired", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean accountExpired;

    @Column(name = "credentials_expired", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean credentialsExpired;

    @Column(name = "account_locked", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean accountLocked;

    @Column(name = "enabled", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
    private boolean enabled;

    @Column(name = "email_verified", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean emailVerified;

    @Column(name = "phone_verified", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean phoneVerified;

    @Version
    private Integer version;

    @CreatedDate
    private LocalDateTime created;

    @LastModifiedDate
    private LocalDateTime modified;

    @CreatedBy
    @Column(name = "created_by")
    private String createdBy;

    @LastModifiedBy
    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.secret;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return !this.credentialsExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !this.accountLocked;
    }

    @Override
    public boolean isAccountNonExpired() {
        return !this.accountExpired;
    }

    @PrePersist
    public void prepersist(){
        this.sku = UUID.randomUUID();
    }
}