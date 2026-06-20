package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dto.WordDto;
import com.saint.kris.service.ContentService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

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

    // maybe add lang, script, and dialect
    @GetMapping("identifier")
    public ResponseEntity<ApiResult<List<ContentDao>>> retrieveIdentifier(@RequestParam(required = false) Integer ordinal,
                                                                    @RequestParam(required = false) Integer row,
                                                                          @RequestParam(required = false)  Integer lang,
                                                                          @RequestParam(required = false)  Integer script,
                                                                          @RequestParam(required = false)  Integer dialect) {
        List<ContentDao> payload = null;
        if(!ObjectUtils.isEmpty(row) && !ObjectUtils.isEmpty(ordinal)){
            payload = contentService.retrieveByOrdinalAndRow(ordinal, row);
        }
        else if(!ObjectUtils.isEmpty(ordinal)){
            payload = contentService.retrieveOrdinal(ordinal);
        }else{
            payload = contentService.retrieveByRow(row);
        }

        if(payload.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        var apiResult = ApiResult.<List<ContentDao>>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
