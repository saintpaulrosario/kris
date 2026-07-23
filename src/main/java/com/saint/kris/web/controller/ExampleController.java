package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import com.saint.kris.service.WordFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("example")
@RequiredArgsConstructor
@Slf4j
public class ExampleController extends BaseLoader implements WordApi<Example, ExampleDao> {
    private final WordFacade<Example,ExampleDao> service;
    private final ModelMapper modelMapper;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest columns = request.getSheet().getColumns();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                int rowNum = getNumeric(row, columns.getExample().getRow());
                int rank = getNumeric(row, columns.getExample().getRank());
                int ordinal = getNumeric(row, columns.getExample().getOrdinal());
                int script = getNumeric(row,columns.getScript().getOrdinal());
                String text = getText(row,columns.getExample().getText());


                log.info("adding example row: {} ordinal: {},  rank {} payload: {} script: {}",
                        row,ordinal,rank,text, script);

                Example example = service.add(rowNum, ordinal, script, null, null, rank, text, null);
                results.add(example);

            }
        }
        Collection<ExampleDao> payloads = modelMapper.map(results,Collection.class);
        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }



    @PutMapping("word")
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> addWord(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest sheetColumns = request.getSheet().getColumns();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                int rowNum = getNumeric(row, sheetColumns.getExample().getRow());
                int rank = getNumeric(row, sheetColumns.getExample().getRank());
                int ordinal = getNumeric(row, sheetColumns.getExample().getOrdinal());
                int script = getNumeric(row,sheetColumns.getScript().getOrdinal());
                int language = getNumeric(row,sheetColumns.getLanguage().getOrdinal());
                int dialect = getNumeric(row,sheetColumns.getDialect().getOrdinal());
                int wordOrdinal = getNumeric(row,sheetColumns.getWord().getOrdinal());
                int wordRank = getNumeric(row,sheetColumns.getWord().getRank());


                log.info("adding example row: {} ordinal: {},  rank {} script: {}",
                        rowNum,ordinal,rank, script);
                Example example = service.update(ordinal,rank,wordOrdinal,wordRank,script,language,dialect);
                //example = service.update(example, ordinal, script, language, dialect, rank,null );
                results.add(example);
            }
        }
        Collection<ExampleDao> payloads = modelMapper.map(results,Collection.class);
        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }




    @PutMapping("image")
    public ResponseEntity<ApiResult<Collection<List<ExampleDao>>>> addImage(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer imageOrdinal = getNumeric(row,request.getRefSheet().getColumns().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getRefSheet().getColumns().getImage().getRank());
                Integer exampleOrdinal = getNumeric(row,request.getRefSheet().getColumns().getExample().getOrdinal());

                Example example =  service.add(exampleOrdinal,imageOrdinal,imageRank);
                results.add(example);
            }
        }

        Collection<List<ExampleDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<ExampleDao>>> apiResult = ApiResult.<Collection<List<ExampleDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleDao>> fetch(
            @PathVariable UUID identifier
    ) {
        ExampleDao payload = service.fetch(identifier).orElseThrow();


        var apiResult = ApiResult.<ExampleDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    private ColumRequest fetchRow(Sheet sheet, ColumRequest refColumnsValues, DocumentRequest request) {
        ColumRequest exampleSheet = request.getSheet().getColumns();
        for(Row sheetRow: sheet){
            if(!isRowEmpty(sheetRow)){
                int ordinal = getNumeric(sheetRow,exampleSheet.getExample().getOrdinal());
                int rank = getNumeric(sheetRow,exampleSheet.getExample().getRank());
                int script = getNumeric(sheetRow,exampleSheet.getScript().getOrdinal());
                String payload = getText(sheetRow,exampleSheet.getExample().getText());

                int refOrdinal = refColumnsValues.getExample().getOrdinal();
                int refScript = refColumnsValues.getScript().getOrdinal();
                int refRank = refColumnsValues.getExample().getRank();

                if(ObjectUtils.nullSafeEquals(ordinal,refOrdinal)
                        && ObjectUtils.nullSafeEquals(rank,refRank)
                        && ObjectUtils.nullSafeEquals(script,refScript)
                ){{
                    refColumnsValues.getExample().setPayload(payload);
                    return refColumnsValues;
                }}
            }
        }
        log.info(refColumnsValues.toString());
        throw new RuntimeException("not a valid example");
    }

    private boolean isValidWord(ColumRequest col,DocumentRequest request) {
        Sheet sheet = getByName(request.getRefSheet().getColumns().getWord().getSheet().getName(),
                request.getLanguage(), request.getVersion());

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                int ordinal = getNumeric(row, 1);
                int script = getNumeric(row, 2);
                int rank = getNumeric(row, 6);
                int language = getNumeric(row, 3);
                int dialect = getNumeric(row, 4);

                if (ObjectUtils.nullSafeEquals(script, col.getScript().getOrdinal())
                        && ObjectUtils.nullSafeEquals(ordinal, col.getWord().getOrdinal())
                        && ObjectUtils.nullSafeEquals(rank, col.getWord().getRank())
                        && ObjectUtils.nullSafeEquals(language, col.getLanguage().getOrdinal())
                        && ObjectUtils.nullSafeEquals(dialect, col.getDialect().getOrdinal())
                ) {

                    return true;
                }
            }
        }
        return false;
    }
}
