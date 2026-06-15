package com.saint.kris.dto;

import lombok.Data;

@Data
public class ContentDto extends BaseIdentityDto {
    private String body;
    private TextDto text;
}
