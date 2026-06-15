package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dto.WordDto;
import com.saint.kris.service.ContentService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("content")
@RequiredArgsConstructor
@Slf4j
public class ContentController {
    private final ContentService contentService;

    @GetMapping
    public ResponseEntity<ApiResult<List<ContentDao>>> retrieveAll() {
        var payload = contentService.retrieveAll();

        var apiResult = ApiResult.<List<ContentDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("{sku}")
    public ResponseEntity<ApiResult<ContentDao>> retrieveBySku(@PathVariable String sku) {
        Optional<ContentDao> result = contentService.retrieveBySku(sku);

        if(result.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        ContentDao payload = result.get();

        var apiResult = ApiResult.<ContentDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
