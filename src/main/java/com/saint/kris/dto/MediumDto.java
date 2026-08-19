package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
public class MediumDto extends IdentifierDto {
    private String content;
    private long size;
    private String encoding;
}
