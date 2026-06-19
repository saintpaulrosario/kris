package com.saint.kris.web.request;


import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@SuperBuilder
public class ContentRequest extends BaseIdentifierRequest {
    private String payload;
    private TextRequest text;
    private List<Integer> types;
    private Integer script;
    private List<Integer> languages;
    private Integer dialect;
}
