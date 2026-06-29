package com.saint.kris.web.controller;

import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Script;
import com.saint.kris.service.DialectService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.DialectRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("dialect")
@RequiredArgsConstructor
public class DialectController extends BaseLoader {
    private final DialectService dialectService;

    @PostMapping
    public ResponseEntity<ApiResult<List<Dialect>>> add(@RequestBody @Valid DialectRequest request){
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        List<Integer> references = getReferences(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        List<Row> referredRows = getReferredRows(words, references, request.getReferenceCol());

        List<Dialect> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, request.getRow());
            int ordinal = getNumeric(row, request.getOrdinal());
            int script = getNumeric(row, request.getScript());
            int language = getNumeric(row, request.getLang());
            String text = getText(row, request.getPayload());

            Dialect result = dialectService.add(script,language,rowNum,ordinal,text);
            results.add(result);
        }
        ApiResult<List<Dialect>> apiResult =  ApiResult.<List<Dialect>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

}
