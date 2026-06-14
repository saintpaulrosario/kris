package com.saint.kris.web.request;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
public class BaseIdentifierRequest {
    private Integer row;
    private  Integer ordinal;
    private  String sku;
}
