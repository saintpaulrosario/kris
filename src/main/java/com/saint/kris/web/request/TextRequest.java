package com.saint.kris.web.request;

import com.saint.kris.model.Types;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class TextRequest extends BaseIdentifierRequest{
    private List<Integer> types;
    // all contents have the same ordinal
    private List<ContentRequest> contents;
    private Integer script;
    private List<Integer> languages;
    private WordRequest word;
}
