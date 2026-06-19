package com.saint.kris.web.api;

import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Word;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface  WordApi {
    //wk   home

    ResponseEntity<ApiResult<List<Word>>> add(WordRequest request);
}
