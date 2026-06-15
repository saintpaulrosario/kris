package com.saint.kris.web.controller;

import com.saint.kris.dao.TextDao;
import com.saint.kris.service.TextService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("text")
@RequiredArgsConstructor
public class TextController {
    private final TextService textService;

    @GetMapping
    public ResponseEntity<ApiResult<List<TextDao>>> retrieveAll() {
        var payload = textService.retrieveAll();
        var apiResult = ApiResult.<List<TextDao>>builder();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }
}
