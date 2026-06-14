package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApiResult<T> {
    public String message;

    @Builder.Default
    private boolean success = true;
    private T payload;
}
