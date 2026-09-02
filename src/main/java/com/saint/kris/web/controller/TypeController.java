package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.TypeContentService;
import com.saint.kris.service.TypePayloadService;
import com.saint.kris.service.TypeService;
import com.saint.kris.service.TypeTextService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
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
@RequestMapping("type")
public class TypeController  extends WordApi<TypeDto, TypeTextDto, TypeContentDto, TypePayloadDto,TypeTraitDto> {
    private  final TypeService service;
    private final TypeTextService textService;
    private final TypeContentService contentService;
    private final TypePayloadService payloadService;

    private final ModelMapper modelMapper;

    private final WordControllerFacade<Type, TypeDao, TypeText, TypeTextDao,
            TypeContent, TypeContentDao, TypePayload,TypePayloadDao,  TypeTrait, TypeTraitDao> facade;


    public TypeController(NumericalConverter numericalConverter, ObjectMapper objectMapper, TypeService typeService, TypeTextService textService, TypeContentService contentService, TypePayloadService payloadService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = typeService;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.modelMapper = modelMapper;

        this.facade = new WordControllerFacade<>(service,textService,contentService,payloadService,null);
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
       Collection<WordModel> models = getReferenceModels(request);
        Collection<Type> entities = facade.add(models);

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

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<TypeDto>>> fetchAll(@RequestParam(name = "page",required = false,defaultValue = "0") Integer page,
                                                                   @RequestParam(name = "page",required = false,defaultValue = "100") Integer size,
                                                                   @RequestParam(name = "scripts",required = false)   Set<String> scripts,
                                                                   @RequestParam(name = "identifiers",required = false) Set<String> identifiers,
                                                                   @RequestParam(name = "rows",required = false)  Set<Integer> rows) {

       Page<TypeDao> dao = facade.fetchAll(page,size,identifiers,scripts);

        List<TypeDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(TypeDto item: dto){
            item.setUrls(Set.of(getTranslationUrl(item.getSku()),getWordUrl(item.getSku())));
            item.getTexts().forEach(x-> x.setUrls(Set.of(getTranslationUrl(x.getSku()),getWordUrl(x.getSku()))));
        }

        Page<TypeDto> pages = new PageImpl<>(dto);
        PagedModel<TypeDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<TypeDto>> apiResult = ApiResult.<PagedModel<TypeDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TypeTextDto>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypeTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeTextDto>>> fetchTexts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypeContentDto>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypeContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @PostMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<TypeContent> results = facade.addContents(models);

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrls(Set.of(getTranslationUrl(dto.getSku()),getWordUrl(dto.getSku())));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypePayloadDto>> fetchPayload(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(@RequestBody DocumentRequest request) {
        throw  new RuntimeException("operation unsupported");
    }

    @Override
    public ResponseEntity<ApiResult<TypePayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypePayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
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
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypeTraitDto>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TypeTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeTraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TypeTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }


}
