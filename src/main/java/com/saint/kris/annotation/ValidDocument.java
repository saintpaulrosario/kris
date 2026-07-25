package com.saint.kris.annotation;

import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
//@Constraint(validatedBy = DocumentRequestValidator.class)
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDocument {

    String message() default "Invalid document";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
