package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.DefinitionTraitDao;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Definition;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.Collection;

@Tag(name = "definition", description = "definition operations")
public abstract class DefinitionApi extends WordApi<DefinitionDto, TextDto, ContentDto, PayloadDto, DefinitionTraitDto> {
    public DefinitionApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> addExample(@Parameter DocumentRequest request);
}
