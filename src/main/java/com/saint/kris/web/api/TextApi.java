package com.saint.kris.web.api;

import com.saint.kris.dao.TextDao;
import com.saint.kris.web.response.ApiResult;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

public interface TextApi<U,I> {

    ResponseEntity<ApiResult<I>> retrieveByIdentifier(UUID identifier);

    ResponseEntity<ApiResult<Page<I>>> fetchAll(
            Integer page,
            Integer size
    );
}
