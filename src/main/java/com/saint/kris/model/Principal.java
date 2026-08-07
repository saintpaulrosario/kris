package com.saint.kris.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Principal {
    private boolean primary;

    //@NotBlank(message = "text is required for principal")
    private String text;
}
