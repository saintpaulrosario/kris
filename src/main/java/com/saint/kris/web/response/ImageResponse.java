package com.saint.kris.web.response;

import lombok.Data;

@Data
public class ImageResponse {
    private String sku;
    private Integer ordinal;
    private Integer row;
    private String payload;
    private Integer type;
}
