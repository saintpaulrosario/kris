package com.saint.kris.annotation;

import com.saint.kris.validator.DocumentRequestValidator;
import com.saint.kris.web.request.DocumentRequest;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.PARAMETER,ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDocument {
    String message() default "Invalid";
    Class<?>[] groups() default {DocumentRequest.class};
    Class<? extends Payload>[] payload() default {};
}
