package com.saint.kris.exception;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class ErrorResponse {
    private String error;
    private String message;
    private String remedy;
    private String uri;
    private Date timestamp;
    private int code;
}