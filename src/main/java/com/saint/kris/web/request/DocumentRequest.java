package com.saint.kris.web.request;

import lombok.Data;

@Data
public class DocumentRequest {
    private String name;
    private String script;
    private Integer version;
    private ReferenceRequest sheet;
    private ReferenceRequest refSheet;
}
