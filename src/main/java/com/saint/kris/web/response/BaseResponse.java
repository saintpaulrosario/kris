package com.saint.kris.web.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseResponse <T> {
    public String message;
    private boolean success;
    private T data;
}
