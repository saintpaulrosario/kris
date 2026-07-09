package com.saint.kris.web.controller;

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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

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
}
