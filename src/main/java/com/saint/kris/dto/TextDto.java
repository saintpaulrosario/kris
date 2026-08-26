package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TextDto extends IdentifierDto{

  // @JsonProperty(index = 5)
   private IdentifierDto script;

   //@JsonProperty(index = 6)
   private IdentifierDto word;

   //@JsonProperty(index = 7)
   private Collection<IdentifierDto> contents;
}
