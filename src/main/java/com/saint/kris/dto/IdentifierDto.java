package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class IdentifierDto {
    private UUID sku;
    private Integer ordinal;
    private String url;
}
