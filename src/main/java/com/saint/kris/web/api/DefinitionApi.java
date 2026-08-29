package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Collection;
import java.util.UUID;

@Tag(name = "definition", description = "definition operations")
public abstract class DefinitionApi extends WordApi<DefinitionDto, TextDto, ContentDto, PayloadDto, DefinitionTraitDto> {
    public DefinitionApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> example(@Parameter DocumentRequest request);

   public abstract ResponseEntity<ApiResult<Collection<DefinitionDto>>> example();

    public abstract ResponseEntity<ApiResult<Collection<DefinitionDto>>> example(UUID identifier);


    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
    public abstract ResponseEntity<ApiResult<Collection<DefinitionDto>>> fetchByTranslationTrait(
            UUID identifier
    );
}
