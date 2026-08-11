package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class IdentifierDto extends AuditDto {
    private UUID sku;
    private Integer ordinal;
    private Set<String> urls;
}
