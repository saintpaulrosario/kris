package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Identifier;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.TranslationText;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.LanguageService;
import com.saint.kris.service.TranslationContentService;
import com.saint.kris.service.TranslationPayloadService;
import com.saint.kris.service.TranslationTextService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.KeyValuePair;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.hibernate.metamodel.mapping.ordering.TranslationContext;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.modelmapper.internal.bytebuddy.implementation.bind.annotation.Default;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.KeyPair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("language")
public class LanguageController extends WordApi<LanguageDto, TranslationTextDto, TranslationContentDto, TranslationPayloadDto,LanguageDao> {
    private final LanguageService service;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final TranslationPayloadService translationPayloadService;
    private final ModelMapper modelMapper;

    public LanguageController(NumericalConverter numericalConverter, ObjectMapper objectMapper, LanguageService service, TranslationTextService textService, TranslationContentService contentService, TranslationPayloadService translationPayloadService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.translationPayloadService = translationPayloadService;
        this.modelMapper = modelMapper;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModelsReferences(request);
        Collection<Language> results = new ArrayList<>();
        for(var model: models){
            Language language = service.add(model.getOrdinal(),model.getScript(),model.getText());
            results.add(language);
        }


        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrl(getLanguageUrl(dto.getSku()));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<LanguageDto>> fetch(@PathVariable UUID sku) {
        LanguageDao dao = service.fetch(sku).orElseThrow();
        LanguageDto dto = getObjectMapper().convertValue(dao,LanguageDto.class);
        dto.setUrl(getLanguageUrl(dto.getSku()));

        var apiResult =  ApiResult.<LanguageDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<LanguageDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                      @RequestParam(defaultValue = "10") Integer size) {
        return null;
    }

    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku) {
        return null;
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {
        return null;
    }

    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayload(@PathVariable UUID sku) {
        return null;
    }

    @PutMapping("script")
    public ResponseEntity<ApiResult<Collection<LanguageDto>>> update(@RequestBody DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<Language> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer language = getNumeric(row,request.getSheet().getLanguage().getOrdinal());
                Integer script = getNumeric(row,request.getSheet().getScript().getOrdinal());
                Language entity = service.update(language,script);
                results.add(entity);
            }
        }

        Collection<LanguageDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<LanguageDto>>() {}.getType()
        );
        var apiResult =  ApiResult.<Collection<LanguageDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageDto>>> addImage(DocumentRequest request) {
        return null;
    }

}
