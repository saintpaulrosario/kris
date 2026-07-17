package com.saint.kris.web.controller;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.ExamplePayload;
import com.saint.kris.service.PayloadFacade;
import com.saint.kris.web.api.PayloadApi;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("payload/example")
@RequiredArgsConstructor
public class ExamplePayloadController implements PayloadApi<ExamplePayload, ExamplePayloadDao> {
    private final PayloadFacade<ExamplePayload,ExamplePayloadDao> service;

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ExamplePayloadDao>> retrieveByIdentifier(@PathVariable UUID identifier) {

        ExamplePayloadDao payload = service.fetch(identifier).orElseThrow();
        ApiResult<ExamplePayloadDao> apiResult = ApiResult.<ExamplePayloadDao>builder().payload(payload).build();

        return ResponseEntity.ok(apiResult);
    }
}
