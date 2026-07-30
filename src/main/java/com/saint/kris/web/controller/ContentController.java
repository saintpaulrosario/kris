package com.saint.kris.web.controller;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.WordContent;
import com.saint.kris.entity.WordText;
import com.saint.kris.exception.AppException;
import com.saint.kris.service.WordContentService;
import com.saint.kris.service.WordTextService;
import com.saint.kris.web.api.ContentApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("word/content")
@Slf4j
public class ContentController extends ContentApi<Content, ContentDao> {
    private final WordContentService contentService;
    private final WordTextService wordTextService;

    public ContentController(NumericalConverter numericalConverter, WordContentService contentService1, WordTextService wordTextService) {
        super(numericalConverter);

        this.contentService = contentService1;
        this.wordTextService = wordTextService;
    }


    @GetMapping
    public ResponseEntity<ApiResult<Collection<ContentDao>>> retrieveAll() {

        var apiResult = ApiResult.<Collection<ContentDao>>builder()
                .payload(null)
                .build();

        return ResponseEntity.ok(apiResult);
    }


    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ContentDao>> retrieveByIdentifier(
            @PathVariable UUID identifier
    ) {
        ContentDao payload = contentService.fetch(identifier).orElseThrow(()-> new AppException("content not found", null));

        var apiResult = ApiResult.<ContentDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody DocumentRequest request) {
        var models = getModels(request);
        Collection<WordContent> results = new ArrayList<>();

        for (var model: models){
            WordText text = wordTextService.fetchByOrdinalAndScript(model.getOrdinal(),model.getScript()).orElseThrow();
            var result = contentService.update(text,model.getRank(),model.getLanguage(),model.getDialect());
            results.add(result);
        }

        Collection<IdentifierResponse> responses =  getModelMapper().map(
                results,
                new TypeToken<Collection<IdentifierResponse>>() {}.getType()
        );


        for(IdentifierResponse response: responses){

            String uri = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{sku}")
                    .buildAndExpand(response.getSku())
                    .toUriString();
//            String uri = ServletUriComponentsBuilder
//                    .fromCurrentContextPath()
//                    .path("/api/words")
//                    .path(response.getSku().toString())
//                    .toUriString();
        }

        var apiResult =  ApiResult.<Collection<IdentifierResponse>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

}
