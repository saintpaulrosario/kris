package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.dao.IdentifierDao;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class TranslationDto extends WordDto {
    Collection<IdentifierDto> texts;
    private Collection<IdentifierDto> examples;
}
