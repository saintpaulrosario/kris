package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Tag(name = "translation", description = "Translation operations")
public abstract class TranslationApi extends WordApi<TranslationDto, TranslationTextDto, TranslationContentDto, TranslationPayloadDto,TranslationTraitDto>{
    public TranslationApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> addDefinition(@Parameter DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> tyoe(@Parameter DocumentRequest request);
}
