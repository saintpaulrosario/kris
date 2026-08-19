package com.saint.kris.web.api;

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

public interface MediumApi<D> {
    ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request);
    ResponseEntity<ApiResult<D>> fetchBySku(UUID sku);
    ResponseEntity<ApiResult<Collection<D>>> fetch(Collection<String> identifiers);
}
