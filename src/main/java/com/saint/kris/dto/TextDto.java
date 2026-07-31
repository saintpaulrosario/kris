package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TextDto extends IdentifierDto{
   private IdentifierDto script;
}
