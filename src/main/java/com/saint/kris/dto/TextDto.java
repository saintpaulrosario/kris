package com.saint.kris.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TextDto extends IdentifierDto{
   private IdentifierDto script;
}
