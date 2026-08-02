package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.LanguageService;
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
@RequestMapping("language")
public class LanguageController extends WordApi<LanguageDao,LanguageDao,LanguageDao,LanguageDao,LanguageDao> {
    private final LanguageService service;

    public LanguageController(NumericalConverter numericalConverter, ObjectMapper objectMapper, LanguageService service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        Collection<WordModel> models = getModelsReferences(request);
        Collection<Language> results = new ArrayList<>();
        for(var model: models){
            Language language = service.add(model.getOrdinal(),model.getScript(),model.getText());
            results.add(language);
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
    public ResponseEntity<ApiResult<LanguageDao>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageDao>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<LanguageDao>>> fetchAll(Integer page, Integer size, Types maya) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguageDao>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguageDao>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguageDao>> fetchPayload(UUID sku) {
        return null;
    }

}
