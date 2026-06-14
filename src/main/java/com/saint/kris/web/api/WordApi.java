package com.saint.kris.web.api;

import com.saint.kris.entity.Word;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

public interface  WordApi {
    ResponseEntity<ApiResult<Word>> add(WordRequest request);
}
