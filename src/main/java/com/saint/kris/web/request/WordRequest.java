package com.saint.kris.web.request;

import com.saint.kris.model.MediaRequest;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class WordRequest extends BaseIdentifierRequest {
    // all text requests have the same ordinal
    private TextRequest text;
    private List<MediaRequest> images;
}
