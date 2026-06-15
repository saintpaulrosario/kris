package com.saint.kris.web.request;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class WordRequest extends BaseIdentifierRequest {
    private List<TextRequest> texts;
}
