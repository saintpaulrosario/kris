package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import com.saint.kris.model.Types;
import com.saint.kris.service.WordFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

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
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest columns = request.getColumns();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                int rowNum = getNumeric(row, columns.getExample().getRow());
                int rank = getNumeric(row, columns.getExample().getRank());
                int ordinal = getNumeric(row, columns.getExample().getOrdinal());
                int script = getNumeric(row,columns.getScript().getOrdinal());
                String text = getText(row,columns.getExample().getText());


                log.info("adding example row: {} ordinal: {},  rank {} payload: {} script: {}",
                        row,ordinal,rank,text, script);

                Example example = service.add(rowNum, ordinal, script, text);
                results.add(example);

            }
        }
        Collection<ExampleDao> payloads = modelMapper.map(results,Collection.class);
        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();
        return null;
        //return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }



    @PutMapping("word")
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> addWord(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest sheetColumns = request.getColumns();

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
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> addImage(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer imageOrdinal = getNumeric(row,request.getColumns().getImage().getOrdinal());
                Integer exampleOrdinal = getNumeric(row,request.getColumns().getExample().getOrdinal());

                Example example =  service.add(exampleOrdinal,imageOrdinal);
                results.add(example);
            }
        }

        Collection<IdentifierResponse> payload = modelMapper.map(results, Collection.class);

        for (IdentifierResponse item : payload) {
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/image/{sku}")
                    .buildAndExpand(item.getSku())
                    .toUriString();

            item.setUrl(url);
        }

        ApiResult<Collection<IdentifierResponse>> apiResult = ApiResult.<Collection<IdentifierResponse>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    @GetMapping
    public ResponseEntity<ApiResult<Page<ExampleDao>>> fetchAll(
            Integer page, Integer size, Types maya) {
        throw new RuntimeException("not implemented");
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

}
