package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.entity.Script;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.ScriptService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.modelmapper.ModelMapper;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("script")
public class ScriptController extends WordApi<ScriptDao,ScriptDao,ScriptDao,ScriptDao,ScriptDao> {
    private final ScriptService service;


    public ScriptController(NumericalConverter numericalConverter, ObjectMapper objectMapper, ScriptService service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(
           @RequestBody DocumentRequest request) {

        Collection<WordModel> models = getModelsReferences(request);
        Collection<Script> results = new ArrayList<>();
        for(var model: models){
          Script script = service.add(model.getOrdinal(),model.getScript(),model.getText());
          results.add(script);
        }

        List<IdentifierDto> responses = getObjectMapper().convertValue(
                results,
                new TypeReference<>() {
                }
        );

        responses.forEach(dto ->{
            dto.setUrl(getTranslationUrl(dto.getSku()));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDao>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<ScriptDao>>> fetchAll(Integer page, Integer size, Types maya) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchPayload(UUID sku) {
        return null;
    }
}
