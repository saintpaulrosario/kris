package com.saint.kris.web.controller;

import com.saint.kris.entity.Language;
import com.saint.kris.service.LanguageService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/language")
@RequiredArgsConstructor
public class LanguageController extends BaseLoader {
    private final LanguageService languageService;

    @PostMapping
    public ResponseEntity<ApiResult<List<Language>>> add(@RequestBody @Valid WordRequest request){
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        List<Integer> references = getReferences(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        Collection<Row> referredRows = getReferredRows(words, references, request.getReferenceCol());

        List<Language> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, 0);
            int ordinal = getNumeric(row, 1);
            int script = getNumeric(row, 2);
            int rank = getNumeric(row, request.getRank());
           // int language = getNumeric(row, 3);

            String text = getText(row, 8);


            Language result = languageService.add(rowNum, ordinal,script,text,rank);

            results.add(result);
        }
        ApiResult<List<Language>> apiResult = ApiResult.<List<Language>>builder()
                .payload(results)
                .build();
        return ResponseEntity.status(201).body(apiResult);
    }
}
