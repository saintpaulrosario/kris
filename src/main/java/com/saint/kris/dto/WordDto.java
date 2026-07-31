package com.saint.kris.dto;

import com.saint.kris.entity.WordText;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;

@Data
@NoArgsConstructor
public class WordDto extends InstructionDto {
    private Collection<InstructionDto> examples;
    private Collection<InstructionDto> texts;
}
