package com.saint.kris.web.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthenticateRequest {
    @NotBlank(message = "principal is required")
    private String principal;

    @NotBlank(message = "secret is required")
    private String secret;
    private String type;
}
