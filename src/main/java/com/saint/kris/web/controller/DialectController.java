package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.DialectService;
import com.saint.kris.service.TranslationContentService;
import com.saint.kris.service.TranslationPayloadService;
import com.saint.kris.service.TranslationTextService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("dialect")
public class DialectController extends WordApi<DialectDto, TranslationTextDto, TranslationContentDto, TranslationPayloadDto,DialectDao> {
    private final DialectService service;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final TranslationPayloadService payloadService;
    private final ObjectMapper objectMapper;
    private final ModelMapper modelMapper;

    public DialectController(NumericalConverter numericalConverter, ObjectMapper objectMapper, DialectService service, TranslationTextService textService, TranslationContentService contentService, TranslationPayloadService payloadService, ObjectMapper objectMapper1, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.objectMapper = objectMapper1;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Dialect> results = new ArrayList<>();
        for(var model: models){
            WordMetadata meta = model.getWord();
            Dialect dialect = service.add(meta.getOrdinal(),meta.getScript(),
                    meta.getText());
            results.add(dialect);
        }
        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

//        responses.forEach(dto ->{
//            dto.setUrl(getTranslationUrl(dto.getSku()));
//        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<DialectDto>> fetch(@PathVariable UUID sku) {
        DialectDao dao = service.fetch(sku).orElseThrow();
        DialectDto dto = objectMapper.convertValue(dao,DialectDto.class);

        var apiResult =  ApiResult.<DialectDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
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
    public ResponseEntity<ApiResult<DialectDao>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectDao>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<DialectDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                      @RequestParam(defaultValue = "10") Integer size,
                                                                      @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                      @RequestHeader(required = false,name = "identifiers") Set<String> identifiers

    ) {
        Page<DialectDao> dao = service.fetchAll(page,size);

        List<DialectDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

//        for(DialectDto dto: dtos){
//            String url =  getTranslationUrl(dto.getSku());
//            dto.setUrl(url);
//
//            dto.getTexts().forEach(text->{
//                String textUrl = getTranslationTextUrl(text.getSku());
//                text.setUrl(textUrl);
//            });
//        }

        Page<DialectDto> pages = new PageImpl<>(dto);
        PagedModel<DialectDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<DialectDto>> apiResult = ApiResult.<PagedModel<DialectDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku) {
        TranslationTextDao dao =  textService.fetch(sku).orElseThrow();
        TranslationTextDto dto = getObjectMapper().convertValue(dao,TranslationTextDto.class);

//        dto.setUrl(getTranslationTextUrl(dto.getSku()));
//        dto.getScript().setUrl(getScriptUrl(dto.getScript().getSku()));
//        dto.getWord().setUrl(getTranslationUrl(dto.getWord().getSku()));
        var apiResult =  ApiResult.<TranslationTextDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }


    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {
        TranslationContentDao dao = contentService.fetch(sku).orElseThrow();
        TranslationContentDto dto = objectMapper.convertValue(dao,TranslationContentDto.class);

        var apiResult =  ApiResult.<TranslationContentDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }


    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayload(@PathVariable UUID sku) {
        TranslationPayloadDao dao = payloadService.fetch(sku).orElseThrow();
        TranslationPayloadDto dto = objectMapper.convertValue(dao,TranslationPayloadDto.class);

        var apiResult =  ApiResult.<TranslationPayloadDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationPayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return null;
    }


    @Override
    @PutMapping("language")
    public ResponseEntity<ApiResult<Collection<DialectDto>>> update(@RequestBody DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<Dialect> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer dialect = getNumeric(row,request.getSheet().getLanguage());
                Integer language = getNumeric(row,request.getSheet().getScript());
                Dialect entity = service.update(dialect,language);
                results.add(entity);
            }
        }

        Collection<DialectDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<DialectDto>>() {}.getType()
        );
        var apiResult =  ApiResult.<Collection<DialectDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
