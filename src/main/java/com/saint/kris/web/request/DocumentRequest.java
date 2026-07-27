package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DocumentRequest {
    private String script;
    private Integer index;
    private Integer version;
    private Converter converter;
    private ColumRequest sheet;
    private ColumRequest reference;
}
