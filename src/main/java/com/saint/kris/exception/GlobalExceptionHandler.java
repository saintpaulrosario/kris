package com.saint.kris.exception;

import com.saint.kris.web.response.ApiResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
    public ResponseEntity<ApiResult<ErrorResponse>> on(SQLIntegrityConstraintViolationException e){
        ApiResult<ErrorResponse> apiResult = ApiResult.<ErrorResponse>builder()
                .success(false)
                .message("request failed")
                //.payload(e.getErrorResponse())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(apiResult);
    }


    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResult<ErrorResponse>> on(AppException e){
        HttpStatusCode code = e.getErrorResponse().getStatusCode();

        ApiResult<ErrorResponse> apiResult = ApiResult.<ErrorResponse>builder()
                .success(false)
                .message("request failed")
                .payload(e.getErrorResponse())
                .build();

        return ResponseEntity.status(code).body(apiResult);
    }

//    @ExceptionHandler(ConstraintViolationException.class)
//    public Map<String, Object> handleConstraintViolationException(
//            ConstraintViolationException ex) {
//
//        Map<String, String> errors = new LinkedHashMap<>();
//
//        for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
//            errors.put(
//                    violation.getPropertyPath().toString(),
//                    violation.getMessage()
//            );
//        }
//
//        return Map.of(
//                "status", HttpStatus.BAD_REQUEST.value(),
//                "errors", errors
//        );
//    }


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