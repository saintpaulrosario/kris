package com.saint.kris.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.web.ErrorResponse;

import java.util.Date;

@Getter
@Setter
@RequiredArgsConstructor
public class AppException extends RuntimeException{
    //private String error;
    //private String message;
    private final String remedy;
    private final Integer code;
    private final ErrorResponse errorResponse;
}
