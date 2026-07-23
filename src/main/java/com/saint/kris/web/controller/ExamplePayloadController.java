package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExamplePayload;
import com.saint.kris.service.PayloadFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.PayloadApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
@RequestMapping("payload/example")
@RequiredArgsConstructor
public class ExamplePayloadController extends BaseLoader implements PayloadApi<ExamplePayload, ExamplePayloadDao>  {
    private final PayloadFacade<ExamplePayload,ExamplePayloadDao> service;
    private final ModelMapper modelMapper;

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExamplePayloadDao>> fetch(@PathVariable UUID identifier) {

        ExamplePayloadDao payload = service.fetch(identifier).orElseThrow();
        ApiResult<ExamplePayloadDao> apiResult = ApiResult.<ExamplePayloadDao>builder().payload(payload).build();

        return ResponseEntity.ok(apiResult);
    }


    @PutMapping("sound")
    @Override
    public ResponseEntity<ApiResult<Collection<List<ExamplePayloadDao>>>> addSound(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<ExamplePayload> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer imageOrdinal = getNumeric(row,request.getRefSheet().getColumns().getSound().getOrdinal());
                Integer imageRank = getNumeric(row,request.getRefSheet().getColumns().getSound().getRank());
                Integer exampleOrdinal = getNumeric(row,request.getRefSheet().getColumns().getExample().getOrdinal());
                Integer exampleRank = getNumeric(row,request.getRefSheet().getColumns().getExample().getRank());
                Integer dialect = getNumeric(row,request.getRefSheet().getColumns().getDialect().getOrdinal());

                ExamplePayload payload =  service.add(exampleOrdinal, exampleRank, imageOrdinal,imageRank,dialect);
                results.add(payload);
            }
        }

        Collection<List<ExamplePayloadDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<ExamplePayloadDao>>> apiResult = ApiResult.<Collection<List<ExamplePayloadDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }
}
