package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public abstract class MediumApi<D> extends BaseApi {
    public MediumApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request);
   public abstract ResponseEntity<ApiResult<D>> fetchBySku(UUID sku);
   public abstract ResponseEntity<ApiResult<Collection<D>>> fetch(Collection<UUID> identifiers);
}
