package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TraitDto extends  IdentifierDto {

    @JsonProperty(index = 1)
    private IdentifierDto payload;

    @JsonProperty(index = 2)
    private IdentifierDto dialect;

    @JsonProperty(index = 3)
    private Collection<IdentifierDto> audios;
}
