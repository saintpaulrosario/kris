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
import com.saint.kris.web.api.DialectApi;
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
public class DialectController extends DialectApi {
    private final DialectService service;
    private final DialectTextService textService;
    private final DialectContentService contentService;
    private final DialectPayloadService payloadService;
    private final ObjectMapper objectMapper;
    private final ModelMapper modelMapper;


    private final WordControllerFacade<Dialect, DialectDao, DialectText, DialectTextDao, DialectContent, DialectContentDao,
            DialectPayload,DialectPayloadDao,
            DialectTrait, DialectTraitDao> facade;

    public DialectController(NumericalConverter numericalConverter, ObjectMapper objectMapper,
                             DialectService service, DialectTextService textService,
                             DialectContentService contentService,
                             DialectPayloadService payloadService,
                             ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.objectMapper = objectMapper;
        this.modelMapper = modelMapper;
        this.facade = new WordControllerFacade<>(service,textService,contentService,payloadService,null);
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Dialect> results = facade.add(models);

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
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectTraitDto>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectTraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<DialectDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                      @RequestParam(defaultValue = "10") Integer size,
                                                                      @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                      @RequestHeader(required = false,name = "identifiers") Set<String> identifiers,
                                                                      @RequestParam(required = false,name = "rows") Set<Integer> rows

    ) {
        Page<DialectDao> dao = service.fetchAll(page,size);

        List<DialectDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        dto.forEach(d->{
            d.setUrls(Set.of(getDialectUrl(d.getSku()),getWordUrl(d.getSku())));
            d.getLanguages().forEach(l-> l.setUrls(Set.of(getLanguageUrl(l.getSku()),getWordUrl(l.getSku()))));
        });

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
    public ResponseEntity<ApiResult<DialectTextDto>> fetchText(@PathVariable UUID sku) {
        DialectTextDao dao =  textService.fetch(sku).orElseThrow();
        DialectTextDto dto = getObjectMapper().convertValue(dao,DialectTextDto.class);

        dto.setUrls(Set.of(getDialectTextUrl(dto.getSku()),getWordTextUrl(dto.getSku())));
        dto.getScript().setUrls(Set.of(getScriptUrl(dto.getScript().getSku()),getWordTextUrl(dto.getScript().getSku())));
        dto.getWord().setUrls(Set.of(getDialectTextUrl(dto.getWord().getSku()),getDialectUrl(dto.getWord().getSku())));
        var apiResult =  ApiResult.<DialectTextDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<DialectTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectTextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }


    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<DialectContentDto>> fetchContent(@PathVariable UUID sku) {
        DialectContentDao dao = contentService.fetch(sku).orElseThrow();
        DialectContentDto dto = objectMapper.convertValue(dao,DialectContentDto.class);

        var apiResult =  ApiResult.<DialectContentDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<DialectContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }


    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<DialectPayloadDto>> fetchPayload(@PathVariable UUID sku) {
        DialectPayloadDao dao = payloadService.fetch(sku).orElseThrow();
        DialectPayloadDto dto = objectMapper.convertValue(dao,DialectPayloadDto.class);

        var apiResult =  ApiResult.<DialectPayloadDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectPayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectPayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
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
