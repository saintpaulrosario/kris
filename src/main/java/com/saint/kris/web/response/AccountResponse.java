package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class AccountResponse {
    private String email;

    private String phone;

    private boolean accountExpired;
    private boolean credentialsExpired;

    private boolean accountLocked;
    private boolean enabled;
    private boolean emailVerified;

    private boolean phoneVerified;
    private Integer version;
    private LocalDateTime created;
    private LocalDateTime modified;
    private String createdBy;
    private String lastModifiedBy;
}
