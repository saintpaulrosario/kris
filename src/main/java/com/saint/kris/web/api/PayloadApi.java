package com.saint.kris.web.api;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.model.Types;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

public interface PayloadApi<U,O> {

    ResponseEntity<ApiResult<O>> retrieveByIdentifier(UUID identifier);
}
