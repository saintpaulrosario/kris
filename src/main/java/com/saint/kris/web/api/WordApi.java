package com.saint.kris.web.api;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface WordApi<T, O> {

    @Tag(name = "word", description = "add new word or example")
    @Operation(summary = "add",
            description = "add new word or example")

    @ApiResponses({
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})

    @Schema
    ResponseEntity<ApiResult<Collection<O>>> add(DocumentRequest request);


    @Tag(name = "word", description = "word")
    @Tag(name = "example", description = "example")
    @Operation(summary = "fetch",
            description = "fetch word or example by it's sku identifier")

    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
    ResponseEntity<ApiResult<O>> fetch(
            UUID identifier
    );

    ResponseEntity<ApiResult<Collection<List<O>>>> addImage(@Parameter DocumentRequest request);
}
