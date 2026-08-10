package com.saint.kris.dto;

import com.saint.kris.entity.Identifier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttributeDto {
    private TextDto text;
    private TextDto script;
    private TextDto dialect;
    private TextDto language;
    private TraitDto trait;
    private Collection<SoundDto> sounds;
}
