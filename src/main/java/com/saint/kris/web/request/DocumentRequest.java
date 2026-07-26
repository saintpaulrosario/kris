package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DocumentRequest {
    private String language;
    private String script;
    private String name;
    private Integer index;
    private Integer version;
    private Converter converter;
    private ColumRequest columns;
}
