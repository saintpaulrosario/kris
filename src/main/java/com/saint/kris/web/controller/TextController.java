package com.saint.kris.web.controller;

import com.saint.kris.dao.TextDao;
import com.saint.kris.service.TextService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("text")
@RequiredArgsConstructor
public class TextController {
    private final TextService textService;

    @GetMapping
    public ResponseEntity<ApiResult<List<TextDao>>> retrieveAll() {
        var payload = textService.retrieveAll();

        ApiResult<List<TextDao>> apiResult = ApiResult.<List<TextDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<TextDao>> retrieveByIdentifier(
            @PathVariable String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name = "ordinal",required = false) boolean ordinal) {

        var payload = textService.retrieveBySku(identifier).orElseThrow(()-> new RuntimeException("not found"));

        ApiResult<TextDao> apiResult = ApiResult.<TextDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    // retriev texts based on word's identifier'
    @GetMapping("{identifier}/word")
    public ResponseEntity<ApiResult<List<TextDao>>> retrieve(
            @PathVariable String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name = "ordinal",required = false) boolean ordinal) {
        var payload = textService.retrieveAllByWordSku(identifier);

        ApiResult<List<TextDao>> apiResult = ApiResult.<List<TextDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
