//package com.saint.kris.validator;
//
//import com.saint.kris.annotation.ValidDocument;
//import com.saint.kris.web.request.DocumentRequest;
//import jakarta.validation.ConstraintValidator;
//import jakarta.validation.ConstraintValidatorContext;
//import org.springframework.stereotype.Component;
//
//@Component
//public class DocumentRequestValidator
//        implements ConstraintValidator<ValidDocument, DocumentRequest> {
//
//
//
//
//    @Override
//    public boolean isValid(
//            DocumentRequest request,
//            ConstraintValidatorContext context) {
//
//        if (request == null) {
//            return true;
//        }
//
//        if (!request.getIsLatin()) {
//
//            if (request.getMapping() == null) {
//                context.disableDefaultConstraintViolation();
//
//                context.buildConstraintViolationWithTemplate(
//                                "Latin converter not provided")
//                        .addPropertyNode("converter")
//                        .addConstraintViolation();
//
//                return false;
//            }
//
//
//            for (int i = 0; i < 10; i++) {
//                if (!request.getMapping().containsKey(i)) {
//
//                    context.disableDefaultConstraintViolation();
//
//                    context.buildConstraintViolationWithTemplate(
//                                    "Missing converter for digit " + i)
//                            .addPropertyNode("converter")
//                            .addConstraintViolation();
//
//                    return false;
//                }
//            }
//        }
//
//        return true;
//    }
//}
