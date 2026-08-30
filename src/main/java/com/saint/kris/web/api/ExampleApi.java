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

@Tag(name = "example", description = "example operations")
public abstract class ExampleApi extends WordApi<ExampleDto, ExampleTextDto, ExampleContentDto, ExamplePayloadDto, ExampleTraitDto>{
    public ExampleApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> definition(@Parameter DocumentRequest request);

}
