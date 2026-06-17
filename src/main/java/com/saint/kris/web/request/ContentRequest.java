package com.saint.kris.web.request;


import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ContentRequest extends BaseIdentifierRequest {
    private String body;
    private TextRequest text;
    private Types type;
    private Integer scriptOrdinal;
    private Integer languageOrdinal;
    private Integer dialectOrdinal;
}
