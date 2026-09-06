package com.saint.kris.client;

import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "benjamin", url = "${client.benjamin.url}")
@Component
public interface BenjaminClient {
    @PostMapping("/email")
    ResponseEntity<ApiResult<Map<String,Object>>> authenticate(@RequestBody Map<String,Object> request);

    @GetMapping("/account")
    ResponseEntity<ApiResult<Map<String,Object>>> test();


    @PostMapping("/account")
     ResponseEntity<Map<String,Object>> create(@RequestBody Map<String,Object> request);
}
