package com.saint.kris.web.controller;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.service.ScriptService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/script")
@RequiredArgsConstructor
@Slf4j
public class ScriptController extends BaseLoader {
    private final ScriptService scriptService;
    final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<ApiResult<List<ScriptDao>>> retrieveAll() {
        List<ScriptDao>  results = scriptService.fetchAll();

        ApiResult<List<ScriptDao>> payload = ApiResult.<List<ScriptDao>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(payload);
    }

    @PostMapping
    public ResponseEntity<ApiResult<List<ScriptDao>>> add(@RequestBody @Valid WordRequest request){
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        List<Integer[]> references = getReferences(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        Collection<Row> referredRows = getReferredRows(words, references,1);

        List<Script> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, request.getRow());
            int ordinal = getNumeric(row, request.getOrdinal());
            int rank = getNumeric(row, request.getRank());

            String text = getText(row, request.getPayload());


            Script result = scriptService.add(rowNum, ordinal,text,rank);
            results.add(result);
        }

        List<ScriptDao> payload = modelMapper.map(results, List.class);

        ApiResult<List<ScriptDao>> apiResult = ApiResult.<List<ScriptDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }



    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ScriptDao>> findByIdentifier(@PathVariable String identifier,
                                                                       @RequestParam(name = "sku",required = false) boolean sku,
                                                                       @RequestParam(name = "ordinal",required = false) boolean ordinal){
        if((ordinal && sku) || (!ordinal && !sku)){
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        ScriptDao payload;
        if(ordinal){
            Integer ordinalValue = Integer.parseInt(identifier);
            payload = scriptService.findByOrdinal(ordinalValue).orElseThrow(()-> new RuntimeException("not found"));
        }else{
            UUID identifierUuid = UUID.fromString(identifier);
            payload = scriptService.findBySku(identifierUuid).orElseThrow(()-> new RuntimeException("not found"));
        }

        ApiResult<ScriptDao> apiResult = ApiResult.<ScriptDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


}
