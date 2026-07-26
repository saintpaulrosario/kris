package com.saint.kris.web.api;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface MediumApi<S,O> {
    ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(DocumentRequest request);
    ResponseEntity<ApiResult<O>> fetchBySku(UUID sku);
}
