package com.saint.kris.web.controller;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.service.PayloadService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("payload")
@RequiredArgsConstructor
public class PayloadController {
    private final PayloadService payloadService;

    @GetMapping
    public ResponseEntity<ApiResult<Collection<PayloadDao>>> retrieveAll() {
        Collection<PayloadDao> payloads = payloadService.fetchAll();

        ApiResult<Collection<PayloadDao>> apiResult = ApiResult.<Collection<PayloadDao>>builder().payload(payloads).build();

        return ResponseEntity.ok(apiResult);
    }

//    @GetMapping("example")
//    public ResponseEntity<ApiResult<Collection<PayloadDao>>> retrieveAllWithExamples() {
//        Collection<PayloadDao> payloads = payloadService.findAllWithExamples();
//
//        ApiResult<Collection<PayloadDao>> apiResult = ApiResult.<Collection<PayloadDao>>builder().payload(payloads).build();
//
//        return ResponseEntity.ok(apiResult);
//    }

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<PayloadDao>> retrieveByIdentifier(@PathVariable UUID identifier) {
        PayloadDao payload = payloadService.fetch(identifier).orElseThrow();

        ApiResult<PayloadDao> apiResult = ApiResult.<PayloadDao>builder().payload(payload).build();

        return ResponseEntity.ok(apiResult);
    }
}
