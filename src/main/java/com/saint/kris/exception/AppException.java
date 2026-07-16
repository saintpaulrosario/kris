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
@Builder
public class AppException extends RuntimeException{
    private final String remedy;
    private final ErrorResponse errorResponse;
}
