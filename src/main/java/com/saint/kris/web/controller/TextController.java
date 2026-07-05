package com.saint.kris.web.controller;

import com.saint.kris.dao.TextDao;
import com.saint.kris.exception.AppException;
import com.saint.kris.service.TextService;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("text")
@RequiredArgsConstructor
public class TextController {
    private final TextService textService;

    @GetMapping
    public ResponseEntity<ApiResult<Collection<TextDao>>> retrieveAll() {
        var payload = textService.retrieveAll();

        ApiResult<Collection<TextDao>> apiResult = ApiResult.<Collection<TextDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

//    @GetMapping("word/{identifier}")
//    public ResponseEntity<ApiResult<List<TextDao>>> retrieveByIdentifier(
//            @PathVariable String identifier,
//            @RequestParam(name = "sku",required = false) boolean sku,
//            @RequestParam(name = "ordinal",required = false) boolean ordinal) {
//
//        if((sku && ordinal) ||(!sku && !ordinal)){
//            throw new RuntimeException("only one of sku or ordinal must be set");
//        }
//        List<TextDao> payload;
//        if(sku){
//            UUID skuUuid = UUID.fromString(identifier);
//             payload = textService.retrieveByWordSku(skuUuid);
//        }else{
//            Integer identifierInt = Integer.parseInt(identifier);
//             payload = textService.retrieveByWordOrdinal(identifierInt);
//        }
//
//        if(payload.isEmpty()){
//            throw new AppException("not found",null);
//        }
//
//        ApiResult<List<TextDao>> apiResult = ApiResult.<List<TextDao>>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }

    // retriev texts based on word's identifier'
//    @GetMapping("{text}/word/{word}")
//    public ResponseEntity<ApiResult<TextDao>> retrieve(
//            @PathVariable UUID text,
//            @PathVariable UUID word, @RequestParam(required = false) boolean sku, @RequestParam(required = false) boolean ordinal) {
//
//
//        TextDao payload = textService.retrieveByTextAndWordSku(text,word)
//                .orElseThrow(()-> new RuntimeException("not found"));
//
//        ApiResult<TextDao> apiResult = ApiResult.<TextDao>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<TextDao>> retrieveByIdentifier(
            @PathVariable UUID identifier) {


        TextDao payload = textService.retrieveBySku(identifier)
                .orElseThrow(()-> new RuntimeException("not found"));

        ApiResult<TextDao> apiResult = ApiResult.<TextDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
