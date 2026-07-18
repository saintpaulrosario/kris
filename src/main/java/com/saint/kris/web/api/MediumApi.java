package com.saint.kris.web.api;

import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.List;

public interface MediumApi<S,O> {
    ResponseEntity<ApiResult<Collection<List<O>>>> add(DocumentRequest request);
}
