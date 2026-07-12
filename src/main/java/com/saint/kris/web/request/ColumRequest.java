package com.saint.kris.web.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ColumRequest {
    private KeyValuePair script;
    private KeyValuePair dialect;
    private KeyValuePair language;
    private KeyValuePair example;
    private KeyValuePair word;
}
