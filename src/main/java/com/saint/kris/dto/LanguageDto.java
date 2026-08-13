package com.saint.kris.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class LanguageDto extends WordDto {
    private Collection<IdentifierDto> scripts;
    private Collection<IdentifierDto> dialects;
}
