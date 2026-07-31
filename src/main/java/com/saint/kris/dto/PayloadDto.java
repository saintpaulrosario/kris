package com.saint.kris.dto;

import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Sound;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class PayloadDto extends IdentifierDto {
    private String value;
    private Collection<IdentifierDto> dialects;
    private Collection<IdentifierDto> sounds;
}
