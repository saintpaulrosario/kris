package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReferenceRequest {
    private Integer name;
    private String language;
    private Integer version;
    private Integer referenceCol;
    private Integer row;
    private KeyValuePair ordinal;
    private Integer script;
    private Integer dialect;
    private Integer type;
    private Integer root;
    private KeyValuePair payload;
}
