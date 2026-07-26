package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import com.saint.kris.service.TextFacade;
import com.saint.kris.web.api.TextApi;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("text")
@RequiredArgsConstructor
public class TextController implements TextApi<Text,TextDao> {
    private final TextFacade<Text,TextDao> service;


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<TextDao>> retrieveByIdentifier(
            @PathVariable UUID identifier) {


        TextDao payload = service.fetch(identifier)
                .orElseThrow(()-> new RuntimeException("not found"));

        ApiResult<TextDao> apiResult = ApiResult.<TextDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Page<TextDao>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {

        Page<TextDao>  payloads = payloads = service.fetchAll(page,size);

        ApiResult<Page<TextDao>> apiResult = ApiResult.<Page<TextDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
