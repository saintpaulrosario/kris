package com.saint.kris.dto;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.entity.WordText;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class WordDto extends InstructionDto {
    private Collection<IdentifierDto> texts;
    private Collection<IdentifierDto> examples;
}
