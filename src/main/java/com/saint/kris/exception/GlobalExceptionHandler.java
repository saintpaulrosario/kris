package com.saint.kris.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final HttpServletRequest request;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> on(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        log.info("input validation exception {}", errors);
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> on(SQLIntegrityConstraintViolationException e){
        //var response = getErrorResponse(ErrorCodes.account_disabled,e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
    }


    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse> on(AppException e){
        //var response = getErrorResponse(ErrorCodes.account_disabled,e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
    }


//    private ErrorResponse getErrorResponse(ErrorCodes errorCode, String message) {
//        var error = ErrorResponse.builder()
//                .uri(request.getRequestURI())
//                .error(errorCode.name())
//                .remedy(errorCode.getValue())
//                .message(message)
//                .build();
//
//        log.info("exception throw with error {} and exception", error);
//        return error;
//    }
}