package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ContentRequest;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.codec.ServerSentEvent.builder;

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

    @GetMapping("identifier")
    public ResponseEntity<ApiResult<WordDao>> retrieveBySkuOrOrdinal(@RequestParam(name = "sku",required = false) String sku,
                                                                     @RequestParam(name = "ordinal",required = false) Integer ordinal) {
        WordDao payload = null;
        if(StringUtils.hasText(sku) && !ObjectUtils.isEmpty(ordinal)){
            payload = wordService.findBySkuAndOrdinal(sku, ordinal).orElse(null);
        }
        else if(StringUtils.hasText(sku)){
            payload = wordService.retrieveBySku(sku).orElse(null);
        }else {
            payload = wordService.retrieveByOrdinal(ordinal).orElse(null);
        }

        if(ObjectUtils.isEmpty(payload)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        var apiResult = ApiResult.<WordDao>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }

}
