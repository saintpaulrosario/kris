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
public class WordDto extends IdentifierDto{
   // @JsonProperty(index = 5)
    private Collection<IdentifierDto> texts;

    private Collection<Integer> rows;
}
