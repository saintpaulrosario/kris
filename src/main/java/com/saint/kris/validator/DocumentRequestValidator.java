package com.saint.kris.validator;

import com.saint.kris.annotation.ValidDocument;
import com.saint.kris.exception.AppException;
import com.saint.kris.model.Types;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.ReferenceRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;
import org.springframework.web.ErrorResponse;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class DocumentRequestValidator
        implements ConstraintValidator<ValidDocument, DocumentRequest> {




    @Override
    public boolean isValid(
            DocumentRequest request,
            ConstraintValidatorContext context) {

        if (request == null) {
            return true;
        }

        if (!request.getIsLatin()) {

            if (request.getConverter() == null) {
                context.disableDefaultConstraintViolation();

                context.buildConstraintViolationWithTemplate(
                                "Latin converter not provided")
                        .addPropertyNode("converter")
                        .addConstraintViolation();

                return false;
            }


            for (int i = 0; i < 10; i++) {
                if (!request.getConverter().containsKey(i)) {

                    context.disableDefaultConstraintViolation();

                    context.buildConstraintViolationWithTemplate(
                                    "Missing converter for digit " + i)
                            .addPropertyNode("converter")
                            .addConstraintViolation();

                    return false;
                }
            }
        }

        return true;
    }
}
