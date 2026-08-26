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

   // @JsonProperty(index = 5)
    private IdentifierDto type;

    //@JsonProperty(index = 6)
    private IdentifierDto payload;

   // @JsonProperty(index = 7)
    private IdentifierDto dialect;

    private IdentifierDto language;

   // @JsonProperty(index = 8)
    private Collection<IdentifierDto> audios;

    private Integer row;
}
