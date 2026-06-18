package com.saint.kris.web.api;

import com.saint.kris.dto.WordDto;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

public interface  WordApi {
    //wk   home

    ResponseEntity<ApiResult<WordDto>> add(WordRequest request);
}
