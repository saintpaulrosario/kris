package com.saint.kris.web.controller;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.service.ScriptService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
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

import java.util.*;

@RestController
@RequestMapping("/script")
@RequiredArgsConstructor
@Slf4j
public class ScriptController extends BaseLoader {
    private final ScriptService scriptService;
    final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<ApiResult<Collection<ScriptDao>>> retrieveAll() {
        Collection<ScriptDao>  results = scriptService.fetchAll();

        ApiResult<Collection<ScriptDao>> payload = ApiResult.<Collection<ScriptDao>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(payload);
    }

    @PostMapping
    public ResponseEntity<ApiResult<Collection<ScriptDao>>> add(@RequestBody @Valid DocumentRequest request){
        // get the script sheet
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        ColumRequest sheetCols = request.getSheet().getColumns();
        ColumRequest refCols = request.getRefSheet().getColumns();
        Collection<Script> results = new ArrayList<>();

        for(Row row : sheet){
            for(Row refRow : refSheet){
                if(!(isRowEmpty(refRow) && isRowEmpty(row))){
                    int refOrdinal = getNumeric(refRow, refCols.getWord().getOrdinal());
                    int ordinal = getNumeric(row, sheetCols.getWord().getOrdinal());

                    if(refCols.getWord().getReference().isOrdinal() && Objects.equals(ordinal, refOrdinal)){
                        int rowNum = getNumeric(refRow, sheetCols.getWord().getRow());
                        int rank  = getNumeric(row, sheetCols.getWord().getRank());
                        String payload = getText(row, sheetCols.getWord().getText());
                        Script result = scriptService.add(rowNum, ordinal,null,null,null,null,payload);
                        results.add(result);
                    }
                }
            }
        }

        Collection<ScriptDao> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<ScriptDao>> apiResult = ApiResult.<Collection<ScriptDao>>builder()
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
            payload = Optional.ofNullable(scriptService.fetch(ordinalValue)).orElseThrow(()-> new RuntimeException("not found"));
        }else{
            UUID identifierUuid = UUID.fromString(identifier);
            payload = Optional.ofNullable(scriptService.fetch(identifierUuid)).orElseThrow(()-> new RuntimeException("not found"));
        }

        ApiResult<ScriptDao> apiResult = ApiResult.<ScriptDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


}
