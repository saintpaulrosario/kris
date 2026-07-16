package com.saint.kris.web.api;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.model.Types;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;

public interface WordApi<T, O> {
    //wk   home

    ResponseEntity<ApiResult<Collection<O>>> add(DocumentRequest request, Types types);

    ResponseEntity<ApiResult<O>> retrieveBySkuOrOrdinal(
            String identifier,
            boolean sku,
            boolean ordinal
    );
}
