package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Example;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.BaseService;
import com.saint.kris.service.ExampleService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/example")
@RequiredArgsConstructor
public class ExampleController extends BaseLoader {
    private final ExampleService exampleService;

    @PostMapping
    public ResponseEntity<ApiResult<Collection<Example>>> add(@RequestBody @Valid WordRequest request) throws IOException {
        Sheet examples = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        Collection<Example> results = new ArrayList<>();
        for(Row row : examples){
            if(!isRowEmpty(row)){
                int rowNum = getNumeric(row,0);
                int ordinal = getNumeric(row, 1);
                List<Integer> words = getNumericList(row, 2);
                List<Integer> ranks = getNumericList(row, 3);
                int script = getNumeric(row, 4);
                int language = getNumeric(row, 5);
                int dialect = getNumeric(row, 6);
                String text = getText(row, 7);
                Integer sound = getNumeric(row, 8);
                // to add images or video
                List<MediaRequest> sounds = new ArrayList<>();
                if(sound != -1){
                   File file =  getFile(sound,"sound").orElse(null);
                   if(file != null){
                      MediaRequest media = getMediaRequest(file);
                        media.setOrdinal(sound);
                       sounds.add(media);
                   }

                }
                Example example = exampleService.add(ordinal, words, ranks,
                        rowNum, script, language, dialect, text, sounds);
                results.add(example);
            }
        }

        ApiResult<Collection<Example>> apiResult = ApiResult.<Collection<Example>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(201).body(apiResult);
    }

    @GetMapping(value = "{identifier}")
    public ResponseEntity<ApiResult<ExampleDao>> add(
            @PathVariable String identifier, @RequestParam(required = false) boolean sku,
            @RequestParam(required = false) boolean ordinal){
        if((ordinal && sku) || (!ordinal && !sku)){
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        ExampleDao payload;
        if(ordinal){
            Integer ordinalValue = Integer.parseInt(identifier);
            payload = exampleService.findByOrdinal(ordinalValue).orElseThrow();
        }else{
            UUID identifierUuid = UUID.fromString(identifier);
            payload = exampleService.findBySku(identifierUuid).orElseThrow();
        }
        ApiResult<ExampleDao> apiResult = ApiResult.<ExampleDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> retrieveAllWithExamples() {
        Collection<ExampleDao> payloads = exampleService.findAll();

        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();

        return ResponseEntity.ok(apiResult);
    }
}
