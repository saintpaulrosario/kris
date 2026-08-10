package com.saint.kris.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WordAttributeDto {
    private TextDto text;
    private TextDto script;
    private TextDto dialect;
    private TextDto language;
    private TraitDto trait;
    private Collection<SoundDto> sounds;
}
