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

@Component
@RequiredArgsConstructor
@Slf4j
public class DocumentRequestValidator implements Validator {
    private final HttpServletRequest servletRequest;

    @Override
    public boolean supports(Class<?> clazz) {
       return clazz.isAnnotationPresent(ValidDocument.class);

    }

    @Override
    public void validate(Object target, Errors errors) {
        DocumentRequest request = (DocumentRequest) target;
        String type = servletRequest.getParameter("type");
        ReferenceRequest reference = request.getRefSheet();
        String refSheetName = reference.getName();
        Collection<Errors> errorsList = new HashSet<>();
        if(StringUtils.hasText(type) && !ObjectUtils.nullSafeEquals(type,refSheetName)){
            FieldError err = new FieldError("refSheet","name","sheet name does not match type");
            errors.addAllErrors(errors);
            ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"FSILED");
            ErrorResponse response = ErrorResponse.builder(null,detail).property("script",err).build();
            throw new AppException("provide validate type",response);
        }

    }

    @Override
    public Errors validateObject(Object target) {
        return Validator.super.validateObject(target);
    }

}
