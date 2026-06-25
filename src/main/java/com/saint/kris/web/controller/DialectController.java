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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("dialect")
@RequiredArgsConstructor
public class DialectController extends BaseLoader {
    private final DialectService dialectService;

    @GetMapping
    public ResponseEntity<ApiResult<Dialect>> add(@RequestBody @Valid DialectRequest request){
        Sheet sheet = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        List<Integer> references = getReferences(sheet, request.getReferenceCol());
        List<Row> referredRows = getReferredRows(sheet, references,1);

        List<Script> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, 0);
            int ordinal = getNumeric(row, 1);
            int script = getNumeric(row, 2);
            int language = getNumeric(row, 3);
            int dialect = getNumeric(row, 4);
            String text = getText(row, 8);

            if(dialect != ordinal){
                throw new RuntimeException("ordinal and dialect should be equal");
            }

            Dialect result = dialectService.add(script,language,rowNum,ordinal,text);
            results.add(null);
        }
        return null;
    }

}
