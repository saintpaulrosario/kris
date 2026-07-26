package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class IdentifierResponse {
    private String sku;
    private Integer ordinal;
    private LocalDateTime createdDate;
    private LocalDateTime  lastModifiedDate;
    private String url;
}
