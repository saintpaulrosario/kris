package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Type;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.TypeService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("type")
public class TypeController  extends WordApi<TypeDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    private  final TypeService service;
    private final ModelMapper modelMapper;
    public TypeController(NumericalConverter numericalConverter, ObjectMapper objectMapper, TypeService typeService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = typeService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
       Collection<WordModel> models = getReferenceModels(request);
        Collection<Type> entities = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata meta = model.getWord();
            Type type = service.add(meta.getOrdinal(),meta.getScript(),
                    meta.getText());
            entities.add(type);
        }
        Collection<IdentifierDto> responses = modelMapper.map(
                entities,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TypeDto>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<TypeDto>>> fetchAll(Integer page, Integer size, Set<String> scripts, Set<String> identifiers) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeDto>>> update(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addSound(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addDefinition(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TraitDto>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }


    @Override
    public ResponseEntity<ApiResult<Collection<PayloadDto>>> fetchPayloads(Collection skus, Set scripts, Set languages, Set dialects) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(Collection skus, Set Script, Set languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection identifiers, Set scripts) {
        return null;
    }

}
