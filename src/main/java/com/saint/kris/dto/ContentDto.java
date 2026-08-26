package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class ContentDto extends IdentifierDto {

    //@JsonProperty(index = 5)
    private IdentifierDto text;

    //@JsonProperty(index = 6)
    private Collection<IdentifierDto> languages;

   // @JsonProperty(index = 7)
    private Collection<IdentifierDto> payloads;

    private Collection<Integer> rows;
}
