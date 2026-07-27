package com.saint.kris.web.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColumRequest {
    private String name;
    private Integer index;
    private KeyValuePair script;
    private KeyValuePair dialect;
    private KeyValuePair language;
    private KeyValuePair example;
    private KeyValuePair word;
    private KeyValuePair image;
    private KeyValuePair sound;
}
