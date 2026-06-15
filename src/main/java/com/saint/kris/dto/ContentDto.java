package com.saint.kris.dto;

import com.saint.kris.model.Types;
import lombok.Data;

@Data
public class ContentDto extends BaseIdentityDto {
    private String body;
    private TextDto text;
    private Types type;
}
