package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
public class IdentifierResponse {
    private UUID sku;
    private Integer ordinal;
    private LocalDateTime createdDate;
    private LocalDateTime  lastModifiedDate;
    private String url;
}
