package com.saint.kris.web.controller;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.service.DialectService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("dialect")
@RequiredArgsConstructor
public class DialectController extends BaseLoader {
    private final DialectService dialectService;

    @GetMapping
    public ResponseEntity<ApiResult<Collection<DialectDao>>> retrieveAll(){
        Collection<DialectDao> results = dialectService.fetchAll();
        ApiResult<Collection<DialectDao>> apiResult = ApiResult.<Collection<DialectDao>>builder()
                .payload(results)
                .build();
        return ResponseEntity.ok(apiResult);
    }

    @PostMapping
    public ResponseEntity<ApiResult<Collection<Dialect>>> add(@RequestBody @Valid DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        ColumRequest sheetCols = request.getSheet().getColumns();
        ColumRequest refCols = request.getRefSheet().getColumns();
        Collection<Dialect> results = new ArrayList<>();

        for(Row row : sheet){
            for(Row refRow : refSheet){
                if(!(isRowEmpty(refRow) && isRowEmpty(row))){
                    int refOrdinal = getNumeric(refRow, refCols.getDialect().getOrdinal());
                    int ordinal = getNumeric(row, sheetCols.getWord().getOrdinal());

                    if(refCols.getDialect().getReference().isOrdinal() && Objects.equals(ordinal, refOrdinal)){
                        int rowNum = getNumeric(row, sheetCols.getWord().getRow());
                        int script = getNumeric(row, sheetCols.getScript().getOrdinal());
                        int language = getNumeric(row, sheetCols.getLanguage().getOrdinal());
                        int rank  = getNumeric(row, sheetCols.getWord().getRank());
                        String payload = getText(row, sheetCols.getWord().getText());
                        Dialect result = dialectService.add(rowNum, ordinal,script,language,null,rank,payload);
                        results.add(result);
                    }
                }
            }
        }
        ApiResult<Collection<Dialect>> apiResult =  ApiResult.<Collection<Dialect>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

}
