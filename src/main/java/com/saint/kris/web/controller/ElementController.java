package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Element;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.ElementService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("element")
@RequiredArgsConstructor
public class ElementController extends BaseLoader {
    private final ModelMapper modelMapper;
    private final ElementService elementService;


    @PostMapping
    public ResponseEntity<ApiResult<Collection<Element>>> add(@RequestBody @Valid WordRequest request) {
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        List<Integer[]> references = getReferences(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
        Collection<Row> referredRows = getReferredRows(words, references,1);


        List<Element> results = new ArrayList<>();

        for(Row row : referredRows){
            int rowNum = getNumeric(row, request.getRow());
            int ordinal = getNumeric(row, request.getOrdinal());
            int script = getNumeric(row, request.getScript());
            int language = getNumeric(row, request.getLang());
            int dialect = getNumeric(row, request.getDialect());
            int rank = getNumeric(row, request.getRank());
            String text = getText(row, request.getPayload());

            Element element = elementService.add(script,language,dialect,rowNum,ordinal,rank,text);
            results.add(element);
        }

        ApiResult<Collection<Element>> apiResult =  ApiResult.<Collection<Element>>builder()
                .payload(results)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }
}
