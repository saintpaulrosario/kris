package com.saint.kris.exception;

import org.springframework.web.ErrorResponse;

public class TextNotFoundException extends AppException{
    public TextNotFoundException(String remedy, Integer code, ErrorResponse errorResponse) {
        super(remedy, code, errorResponse);
    }
}
