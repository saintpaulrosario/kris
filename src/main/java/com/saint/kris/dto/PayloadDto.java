package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class PayloadDto extends IdentifierDto {

    //@JsonProperty(index = 5)
    private String value;

    private String checkSum;

   // @JsonProperty(index = 6)
    private IdentifierDto content;

    private IdentifierDto language;

    //@JsonProperty(index = 7)
    private Collection<IdentifierDto> dialects;

   // @JsonProperty(index = 8)
    private Collection<IdentifierDto> traits;

    private Collection<IdentifierDto> types;

    private Collection<Integer> rows;
}
