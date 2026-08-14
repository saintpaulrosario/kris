package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.DialectService;
import com.saint.kris.service.TranslationContentService;
import com.saint.kris.service.TranslationPayloadService;
import com.saint.kris.service.TranslationTextService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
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
        Collection<WordModel> models = getModelsReferences(request);
        Collection<Dialect> results = new ArrayList<>();
        for(var model: models){
            Dialect dialect = service.add(model.getOrdinal(),model.getScript(),
                    model.getLanguage(),model.getDialect(),
                    model.getText());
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
    public ResponseEntity<ApiResult<Collection<DialectDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationPayloadDto>>> addSound(DocumentRequest request) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<DialectDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                      @RequestParam(defaultValue = "10") Integer size,
                                                                      @RequestHeader(name = "scripts", required = false) Set<String> scripts
                                                                      ) {
        Page<DialectDao> results = service.fetchAll(page,size);
        List<DialectDao> daos = results.getContent();

        List<DialectDto> dtos = getObjectMapper().convertValue(
                daos,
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

        Page<DialectDto> pages = new PageImpl<>(dtos);
        PagedModel<DialectDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<DialectDto>> apiResult = ApiResult.<PagedModel<DialectDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationTextDto>>> fetchAllTexts(Integer page, Integer size) {
        return null;
    }

    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationContentDto>>> fetchAllContents(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationContentDto>>> fetchAllPayloads(Integer page, Integer size) {
        return null;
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
    @PutMapping("language")
    public ResponseEntity<ApiResult<Collection<DialectDto>>> update(@RequestBody DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<Dialect> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer dialect = getNumeric(row,request.getSheet().getLanguage().getOrdinal());
                Integer language = getNumeric(row,request.getSheet().getScript().getOrdinal());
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
