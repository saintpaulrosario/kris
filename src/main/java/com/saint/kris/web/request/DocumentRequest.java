package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Set;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DocumentRequest {
    private String language;
    private String script;
    private int version;
    private ReferenceRequest sheet;
    private ReferenceRequest refSheet;
}
