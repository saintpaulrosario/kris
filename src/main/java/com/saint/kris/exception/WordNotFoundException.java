package com.saint.kris.exception;

import org.springframework.web.ErrorResponse;

public class WordNotFoundException extends AppException{
    public WordNotFoundException(String remedy, Integer code, ErrorResponse errorResponse) {
        super(remedy, code, errorResponse);
    }
}
