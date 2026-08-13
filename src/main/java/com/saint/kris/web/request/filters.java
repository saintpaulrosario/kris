package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class filters {

    private Boolean rank;
    private Boolean ordinal;
    private Boolean row;
    private Boolean root;
    private Boolean text;
}