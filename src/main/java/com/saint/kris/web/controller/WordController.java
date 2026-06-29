package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("word")
@RequiredArgsConstructor
public class WordController implements WordApi {
    private final ModelMapper modelMapper;
    private final WordService wordService;

    @PostMapping
    @Override
    @Transactional
    public ResponseEntity<ApiResult<Word>> add(@RequestBody @Valid WordRequest request) {
        Word result = wordService.save(request);

       // WordDto payload = modelMapper.map(result, WordDto.class);

        ApiResult<Word> apiResult = ApiResult.<Word>builder()
                .success(true)
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<List<WordDao>>> retrieveAll() {
        List<WordDao> payload = wordService.retrieveAll();
        var apiResult = ApiResult.<List<WordDao>>builder().payload(payload).build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<WordDao>> retrieveBySkuOrOrdinal(
            @PathVariable String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name = "ordinal",required = false) boolean ordinal) {
        WordDao payload;
        if((ordinal && sku) || (!ordinal && !sku)){
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        else if(!ObjectUtils.isEmpty(sku)){
            UUID skuUuid = UUID.fromString(identifier);
            payload = wordService.retrieveBySku(skuUuid).orElse(null);
        }else {
            Integer ordinalInt = Integer.parseInt(identifier);
            payload = wordService.retrieveByOrdinal(ordinalInt).orElse(null);
        }

        if(ObjectUtils.isEmpty(payload)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        var apiResult = ApiResult.<WordDao>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }

}
