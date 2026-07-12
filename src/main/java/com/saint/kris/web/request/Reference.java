package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Reference {
    private boolean rank;
    private boolean ordinal;
    private boolean row;
    private boolean root;
    private boolean text;
}
