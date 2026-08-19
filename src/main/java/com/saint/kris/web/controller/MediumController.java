package com.saint.kris.web.controller;

import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.MediumDto;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.UUID;

public class MediumController implements MediumApi<MediumDto> {
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<MediumDto>> fetchBySku(UUID sku) {
        return null;
    }
}
