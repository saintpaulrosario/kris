package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.ScriptApi;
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
@RequestMapping("script")
public class ScriptController extends ScriptApi {
    private final ScriptService service;
    private final ScriptTextService textService;
    private final ScriptContentService contentService;
    private final ScriptPayloadService payloadService;
    private final ScriptTraitService traitService;
    private final ModelMapper modelMapper;

    private final WordControllerFacade<Script, ScriptDao, ScriptText, ScriptTextDao, ScriptContent, ScriptContentDao,
            ScriptPayload,ScriptPayloadDao,
            ScriptTrait, ScriptTraitDao> facade;

    public ScriptController(NumericalConverter numericalConverter, ObjectMapper objectMapper,
                            ScriptService service, ScriptTextService textService,
                            ScriptContentService contentService, ScriptPayloadService payloadService,
                            ScriptTraitService traitService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.traitService = traitService;
        this.modelMapper = modelMapper;
        this.facade = new WordControllerFacade<>(service,textService,contentService,payloadService,traitService);
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(
           @RequestBody DocumentRequest request) {

        Collection<WordModel> models = getReferenceModels(request);
        Collection<Script> results = facade.add(models);

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrls(Set.of(getScriptUrl(dto.getSku()),getWordUrl(dto.getSku())));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<ScriptDto>> fetch(@PathVariable UUID sku) {
        ScriptDao dao = service.fetch(sku).orElseThrow();
        ScriptDto dto = getObjectMapper().convertValue(dao, ScriptDto.class);
        dto.setUrls(Set.of(getScriptUrl(dto.getSku()),getWordUrl(dto.getSku())));

        dto.getTexts().forEach(x-> x.setUrls(Set.of(getScriptTextUrl(x.getSku()),getWordTextUrl(x.getSku()))));

        var apiResult =  ApiResult.<ScriptDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<ScriptDto>>>
    fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                     @RequestParam(defaultValue = "10") Integer size,
                                                                     @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                     @RequestHeader(required = false,name = "identifiers") Set<String> identifiers,
             @RequestParam(required = false,name = "rows") Set<Integer> rows

    ) {
        Page<ScriptDao> dao = service.fetchAll(page,size);

        List<ScriptDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(ScriptDto item: dto){
            item.setUrls(Set.of(getScriptUrl(item.getSku()),getWordUrl(item.getSku())));

            item.getTexts().forEach(text-> text.setUrls(Set.of(getWordTextUrl(text.getSku()),getScriptTextUrl(text.getSku()))));
        }

        Page<ScriptDto> pages = new PageImpl<>(dto);
        PagedModel<ScriptDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<ScriptDto>> apiResult = ApiResult.<PagedModel<ScriptDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<ScriptTextDto>> fetchText(@PathVariable UUID sku) {
        ScriptTextDao dao = textService.fetch(sku).orElseThrow();
        ScriptTextDto dto = getObjectMapper().convertValue(dao, ScriptTextDto.class);

        dto.setUrls(Set.of(getScriptTextUrl(dto.getSku()),getWordTextUrl(dto.getSku())));
        dto.getWord().setUrls(Set.of(getWordUrl(dto.getWord().getSku()),getScriptUrl(dto.getWord().getSku())));
        dto.getContents().forEach(x-> x.setUrls(Set.of(getWordContentUrl(x.getSku()),getScriptContentUrl(x.getSku()))));

        ApiResult<ScriptTextDto> apiResult = ApiResult.<ScriptTextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ScriptTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptTextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<ScriptContentDto>> fetchContent(@PathVariable UUID sku) {
        ScriptContentDao dao = contentService.fetch(sku).orElseThrow();

        ScriptContentDto dto = getObjectMapper().convertValue(dao, ScriptContentDto.class);

        dto.setUrls(Set.of(getWordContentUrl(dto.getSku()),getScriptContentUrl(dto.getSku())));
        dto.getText().setUrls(Set.of(getWordTextUrl(dto.getText().getSku()),getScriptTextUrl(dto.getText().getSku())));
        dto.getPayloads().forEach(x-> x.setUrls(Set.of(getWordPayloadUrl(x.getSku()),getScriptPayloadUrl(x.getSku()))));
        dto.getLanguages().forEach(x->x.setUrls(Set.of(getLanguageUrl(x.getSku()),getWordUrl(x.getSku()))));

        ApiResult<ScriptContentDto> apiResult = ApiResult.<ScriptContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ScriptContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }


    @Override
    public ResponseEntity<ApiResult<Collection<ScriptContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }


    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<ScriptPayloadDto>> fetchPayload(@PathVariable UUID sku) {

        ScriptPayloadDao dao = payloadService.fetch(sku).orElseThrow();
        ScriptPayloadDto dto = getObjectMapper().convertValue(dao, ScriptPayloadDto.class);

        dto.setUrls(Set.of(getTranslationPayloadUrl(dto.getSku()),getWordPayloadUrl(dto.getSku())));
        dto.getContent().setUrls(Set.of(getTranslationContentUrl(dto.getContent().getSku()),getWordPayloadUrl(dto.getContent().getSku())));
        dto.getDialects().forEach(x-> x.setUrls(Set.of(getDialectUrl(x.getSku()),getWordUrl(x.getSku()))));
        dto.getTraits().forEach(x-> x.setUrls(Set.of(getTranslationTraitUrl(x.getSku()),getScriptTraitUrl(x.getSku()))));

        ApiResult<ScriptPayloadDto> apiResult = ApiResult.<ScriptPayloadDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptPayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptPayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return null;
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDto>>> update(DocumentRequest request) {
        return null;
    }

    @PostMapping("image")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ScriptTraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        ScriptTraitDao dao = traitService.fetch(sku).orElseThrow();
        ScriptTraitDto dto = getObjectMapper().convertValue(dao,ScriptTraitDto.class);

        dto.getDialect().setUrls(Set.of(getWordUrl(dto.getDialect().getSku()),getDialectUrl(dto.getSku())));
        dto.getPayload().setUrls(Set.of(getWordPayloadUrl(dto.getPayload().getSku()),getDialectPayloadUrl(dto.getPayload().getSku())));

        ApiResult<ScriptTraitDto> apiResult = ApiResult.<ScriptTraitDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ScriptTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptTraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }

}
