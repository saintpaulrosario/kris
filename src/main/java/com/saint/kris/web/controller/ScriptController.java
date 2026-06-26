package com.saint.kris.web.controller;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dto.ScriptDto;
import com.saint.kris.entity.Script;
import com.saint.kris.service.ScriptService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ScriptRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/script")
@RequiredArgsConstructor
@Slf4j
public class ScriptController extends BaseLoader {
    private final ScriptService scriptService;
    final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<ApiResult<List<ScriptDto>>> add(@RequestBody @Valid ScriptRequest request){
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        List<Integer> references = getReferences(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        List<Row> referredRows = getReferredRows(words, references,1);

        List<Script> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, 0);
            int ordinal = getNumeric(row, 1);

            String text = getText(row, 8);


            Script result = scriptService.add(rowNum, ordinal,text);
            results.add(result);
        }

        List<ScriptDto> payload = modelMapper.map(results, List.class);

        ApiResult<List<ScriptDto>> apiResult = ApiResult.<List<ScriptDto>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<List<ScriptDao>>> fetchAll(){
        List<ScriptDao> payload = scriptService.fetchAll();

        ApiResult<List<ScriptDao>> apiResult = ApiResult.<List<ScriptDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


}
