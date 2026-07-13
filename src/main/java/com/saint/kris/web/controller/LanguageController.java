package com.saint.kris.web.controller;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.service.LanguageService;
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
@RequestMapping("/language")
@RequiredArgsConstructor
public class LanguageController extends BaseLoader {
    private final LanguageService languageService;

    @GetMapping
    public ResponseEntity<ApiResult<Collection<LanguageDao>>> retrieveAll(){
        Collection<LanguageDao> results = languageService.fetchAll();
        ApiResult<Collection<LanguageDao>> payload = ApiResult.<Collection<LanguageDao>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(payload);
    }

    @PostMapping
    public ResponseEntity<ApiResult<Collection<Language>>> add(@RequestBody @Valid DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        ColumRequest sheetCols = request.getSheet().getColumns();
        ColumRequest refCols = request.getRefSheet().getColumns();
        Collection<Language> results = new ArrayList<>();

        for(Row row : sheet){
            for(Row refRow : refSheet){
                if(!(isRowEmpty(refRow) && isRowEmpty(row))){
                    int refOrdinal = getNumeric(refRow, refCols.getLanguage().getOrdinal());
                    int ordinal = getNumeric(row, sheetCols.getWord().getOrdinal());

                    if(refCols.getLanguage().getReference().isOrdinal() && Objects.equals(ordinal, refOrdinal)){
                        int script = getNumeric(row, sheetCols.getScript().getOrdinal());
                        int rank  = getNumeric(row, sheetCols.getWord().getRank());
                        int rowNum = getNumeric(row, sheetCols.getWord().getRow());
                        String payload = getText(row, sheetCols.getWord().getText());
                        Language result = languageService.add(rowNum, ordinal,script,null,null,rank,payload);
                        results.add(result);
                    }
                }
            }
        }
        ApiResult<Collection<Language>> apiResult = ApiResult.<Collection<Language>>builder()
                .payload(results)
                .build();
        return ResponseEntity.status(201).body(apiResult);
    }
}
