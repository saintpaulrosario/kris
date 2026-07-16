package com.saint.kris.web.controller;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.ExamplePayload;
import com.saint.kris.entity.Payload;
import com.saint.kris.model.Types;
import com.saint.kris.service.PayloadFacade;
import com.saint.kris.service.PayloadService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("payload")
@RequiredArgsConstructor
public class PayloadController {
    private final PayloadFacade<Payload,PayloadDao> payloadService;
    private final PayloadFacade<ExamplePayload,ExamplePayloadDao> examplePayloadService;



    @GetMapping
    public ResponseEntity<ApiResult<Collection<PayloadDao>>> retrieveAll() {
        Collection<PayloadDao> payloads = payloadService.fetchAll();

        ApiResult<Collection<PayloadDao>> apiResult = ApiResult.<Collection<PayloadDao>>builder().payload(payloads).build();

        return ResponseEntity.ok(apiResult);
    }


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<PayloadDao>> retrieveByIdentifier(@PathVariable UUID identifier,
                                                                      @RequestParam(name = "type",required = false) Types type) {

        PayloadDao payload;
        if(Types.EXAMPLE.equals(type)){
            payload = examplePayloadService.fetch(identifier).orElseThrow();
        }else{
            payload = payloadService.fetch(identifier).orElseThrow();
        }

        ApiResult<PayloadDao> apiResult = ApiResult.<PayloadDao>builder().payload(payload).build();

        return ResponseEntity.ok(apiResult);
    }
}
