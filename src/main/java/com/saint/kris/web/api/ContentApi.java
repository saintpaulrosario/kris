package com.saint.kris.web.api;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.model.Types;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.UUID;

public interface ContentApi<U,V> {

    ResponseEntity<ApiResult<V>> retrieveByIdentifier(
            @PathVariable UUID identifier
    );

    ResponseEntity<ApiResult<Page<V>>> fetchAll(
            Integer page,
            Integer size
    );

    ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(DocumentRequest request);
}
