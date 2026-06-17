package com.saint.kris.web.request;

import com.saint.kris.model.Types;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@NoArgsConstructor
@SuperBuilder
public class TextRequest extends BaseIdentifierRequest{
    private List<Types> types;
    // all contents have the same ordinal
    private List<ContentRequest> contents;
    private Integer scriptOrdinal;
    private Integer languageOrdinal;
    private WordRequest word;
}
