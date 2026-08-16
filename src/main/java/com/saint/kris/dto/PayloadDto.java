package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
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
    private String value;
    private IdentifierDto script;
    private IdentifierDto content;
    private Collection<IdentifierDto> dialects;
    private Collection<IdentifierDto> sounds;
}
