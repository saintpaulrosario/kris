package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TextDto extends IdentifierDto{
   private IdentifierDto script;
   private IdentifierDto word;
   private Collection<IdentifierDto> contents;
}
