package com.saint.kris.web.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KeyValuePair {
    private Integer rank;
    private Integer ordinal;
    private Integer row;
    private Integer root;
    private Integer text;
    private String payload;
    private Reference reference;
    private ColumRequestSheet sheet;
}
