package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
public class MediumDto extends IdentifierDto {

   // @JsonProperty(index = 1)
    private String content;

   // @JsonProperty(index = 2)
    private long size;

   // @JsonProperty(index = 3)
    private String encoding;
}
