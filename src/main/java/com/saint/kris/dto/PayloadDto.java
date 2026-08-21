package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Sound;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class PayloadDto extends IdentifierDto {

    @JsonProperty(index = 1)
    private String value;
    @JsonProperty(index = 2)
    private IdentifierDto content;

    @JsonProperty(index = 3)
    private Collection<IdentifierDto> dialects;

    @JsonProperty(index = 5)
    private Collection<IdentifierDto> traits;

    @JsonProperty(index = 4)
    private Collection<IdentifierDto> sounds;
}
