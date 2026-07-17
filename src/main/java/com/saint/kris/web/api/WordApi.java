package com.saint.kris.web.api;

import com.saint.kris.model.Types;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Collection;

public interface WordApi<T, O> {
    //wk   home


    @Tag(name = "account", description = "provision user account with mariel")
    @Operation(summary = "provision a user account",
            description = "provision a new account. The response is created account metadata.")

    @ApiResponses({
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
    ResponseEntity<ApiResult<Collection<O>>> add(DocumentRequest request, Types maya);

    ResponseEntity<ApiResult<O>> retrieveBySkuOrOrdinal(
            String identifier,
            boolean sku,
            boolean ordinal
    );
}
