package com.saint.kris.web.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApiResult<T> {

    @JsonProperty(index = 1)
    public String message;

    @JsonProperty(index = 2)
    @Builder.Default
    private boolean success = true;

    @JsonProperty(index = 3)
    private T payload;
}
