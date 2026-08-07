package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.ScriptService;
import com.saint.kris.service.TranslationContentService;
import com.saint.kris.service.TranslationPayloadService;
import com.saint.kris.service.TranslationTextService;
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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("script")
public class ScriptController extends WordApi<ScriptDto, TranslationTextDto, TranslationContentDto,TranslationPayloadDto,ScriptDao> {
    private final ScriptService service;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final TranslationPayloadService payloadService;
    private final ModelMapper modelMapper;


    public ScriptController(NumericalConverter numericalConverter, ObjectMapper objectMapper, ScriptService service, TranslationTextService textService, TranslationContentService contentService, TranslationPayloadService payloadService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.modelMapper = modelMapper;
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

//        List<IdentifierDto> responses = getObjectMapper().convertValue(
//                results,
//                new TypeReference<>() {
//                }
//        );
//
        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrl(getScriptUrl(dto.getSku()));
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
        dto.setUrl(getScriptUrl(dto.getSku()));


        dto.getTexts().forEach(x-> x.setUrl(getTranslationTextUrl(x.getSku())));

        var apiResult =  ApiResult.<ScriptDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<ScriptDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                     @RequestParam(defaultValue = "10") Integer size) {
        Page<ScriptDao> dao = service.fetchAll(page,size);


        List<ScriptDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(ScriptDto item: dto){
            String url =  getTranslationUrl(item.getSku());
            item.setUrl(url);

            item.getTexts().forEach(text->{
                String textUrl = getTranslationTextUrl(text.getSku());
                text.setUrl(textUrl);
            });
        }

        Page<ScriptDto> pages = new PageImpl<>(dto);
        PagedModel<ScriptDto> pagedModel = new PagedModel<>(pages);



        ApiResult<PagedModel<ScriptDto>> apiResult = ApiResult.<PagedModel<ScriptDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("test")
    public ResponseEntity<ApiResult<Collection<ScriptDto>>> fetchAll2(@RequestParam(defaultValue = "0") Integer page,
                                                                     @RequestParam(defaultValue = "10") Integer size) {
        Page<ScriptDao> dao = service.fetchAll(page,size);


        List<ScriptDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(ScriptDto item: dto){
            String url =  getTranslationUrl(item.getSku());
            item.setUrl(url);

            item.getTexts().forEach(text->{
                String textUrl = getTranslationTextUrl(text.getSku());
                text.setUrl(textUrl);
            });
        }

        Page<ScriptDto> pages = new PageImpl<>(dto);
        PagedModel<ScriptDto> pagedModel = new PagedModel<>(pages);



        ApiResult<Collection<ScriptDto>> apiResult = ApiResult.<Collection<ScriptDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku) {
        TranslationTextDao dao = textService.fetch(sku).orElseThrow();
        TranslationTextDto dto = getObjectMapper().convertValue(dao, TranslationTextDto.class);

        dto.setUrl(getTranslationTextUrl(dto.getSku()));
        dto.getWord().setUrl(getTranslationUrl(dto.getSku()));
        dto.getContents().forEach(x-> getTranslationContentUrl(dto.getSku()));

        ApiResult<TranslationTextDto> apiResult = ApiResult.<TranslationTextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {
        TranslationContentDao dao = contentService.fetch(sku).orElseThrow();

        TranslationContentDto dto = getObjectMapper().convertValue(dao, TranslationContentDto.class);

        dto.setUrl(getTranslationContentUrl(dto.getSku()));
        dto.getText().setUrl(getTranslationUrl(dto.getText().getSku()));
        dto.getPayloads().forEach(x-> x.setUrl(getTranslationPayloadUrl(x.getSku())));
        dto.getLanguages().forEach(x->x.setUrl(getLanguageUrl(x.getSku())));

        ApiResult<TranslationContentDto> apiResult = ApiResult.<TranslationContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayload(@PathVariable UUID sku) {
        TranslationPayloadDao dao = payloadService.fetch(sku).orElseThrow();
        TranslationPayloadDto dto = getObjectMapper().convertValue(dao, TranslationPayloadDto.class);

        dto.setUrl(getTranslationPayloadUrl(dto.getSku()));
        dto.getContent().setUrl(getTranslationContentUrl(dto.getContent().getSku()));
        dto.getLanguages().forEach(x-> x.setUrl(getLanguageUrl(x.getSku())));
        dto.getDialects().forEach(x-> x.setUrl(getDialectUrl(x.getSku())));
        dto.getTraits().forEach(x-> x.setUrl(getTranslationTraitUrl(x.getSku())));

        ApiResult<TranslationPayloadDto> apiResult = ApiResult.<TranslationPayloadDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDto>>> update(DocumentRequest request) {
        return null;
    }


    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDto>>> addImage(DocumentRequest request) {
        return null;
    }
}
