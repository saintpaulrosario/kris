package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.DialectDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Script;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.DialectService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("dialect")
public class DialectController extends WordApi<DialectDao,DialectDao,DialectDao,DialectDao,DialectDao> {
    private final DialectService service;

    public DialectController(NumericalConverter numericalConverter, ObjectMapper objectMapper, DialectService service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        Collection<WordModel> models = getModelsReferences(request);
        Collection<Dialect> results = new ArrayList<>();
        for(var model: models){
            Dialect dialect = service.add(model.getOrdinal(),model.getScript(),model.getText());
            results.add(dialect);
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
    public ResponseEntity<ApiResult<DialectDao>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectDao>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<DialectDao>>> fetchAll(Integer page, Integer size, Types maya) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchPayload(UUID sku) {
        return null;
    }
}
