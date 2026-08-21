package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Language;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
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
@RequestMapping("language")
public class LanguageController extends WordApi<LanguageDto, TranslationTextDto, TranslationContentDto, TranslationPayloadDto,LanguageDao> {
    private final LanguageService service;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final TranslationPayloadService payloadService;
    private final ModelMapper modelMapper;
    private final TranslationService translationService;

    public LanguageController(NumericalConverter numericalConverter, ObjectMapper objectMapper, LanguageService service, TranslationTextService textService, TranslationContentService contentService, TranslationPayloadService payloadService, ModelMapper modelMapper, TranslationService translationService) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.modelMapper = modelMapper;
        this.translationService = translationService;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Language> results = new ArrayList<>();
        for(var model: models){
            WordMetadata meta = model.getWord();
            Language language = service.add(meta.getOrdinal(),meta.getScript(),meta.getText());
            results.add(language);
        }

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

//        responses.forEach(dto ->{
//            dto.setUrl(getLanguageUrl(dto.getSku()));
//        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<LanguageDto>> fetch(@PathVariable UUID sku) {
        //Language language = service.fetchEntity(sku).orElseThrow();
        LanguageDao dao = service.fetch(sku).orElseThrow();
        LanguageDto dto = getObjectMapper().convertValue(dao,LanguageDto.class);
      //  dto.setUrl(getLanguageUrl(dto.getSku()));

        var apiResult =  ApiResult.<LanguageDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<LanguageDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                       @RequestParam(defaultValue = "10") Integer size,
                                                                       @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                       @RequestHeader(required = false,name = "identifiers") Set<String> identifiers
                                                                       ) {
        Page<LanguageDao> dao = service.fetchAll(page,size);


        List<LanguageDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

//        for(LanguageDto item: dto){
//            String url =  getTranslationUrl(item.getSku());
//            item.setUrl(url);
//
//            item.getDialects().forEach(y-> y.setUrl(getDialectUrl(y.getSku())));
//            item.getScripts().forEach(t -> t.setUrl(getScriptUrl(t.getSku())));
//            item.getTexts().forEach(text->{
//                String textUrl = getTranslationTextUrl(text.getSku());
//                text.setUrl(textUrl);
//            });
//        }

        Page<LanguageDto> pages = new PageImpl<>(dto);
        PagedModel<LanguageDto> pagedModel = new PagedModel<>(pages);



        ApiResult<PagedModel<LanguageDto>> apiResult = ApiResult.<PagedModel<LanguageDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku) {
        TranslationTextDao dao = textService.fetch(sku).orElseThrow();
        TranslationTextDto dto = getObjectMapper().convertValue(dao,TranslationTextDto.class);

//        dto.setUrl(getLanguageUrl(dto.getSku()));
//        dto.getContents().forEach(c-> getTranslationContentUrl(c.getSku()));
//        dto.getWord().setUrl(getTranslationUrl(dto.getWord().getSku()));

        ApiResult<TranslationTextDto> apiResult = ApiResult.<TranslationTextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }


    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {
        TranslationContentDao dao = contentService.fetch(sku).orElseThrow();
        TranslationContentDto dto = getObjectMapper().convertValue(dao,TranslationContentDto.class);

//        dto.getLanguages().forEach(l-> getLanguageUrl(l.getSku()));
//        dto.getText().setUrl(getTranslationUrl(dto.getSku()));

        ApiResult<TranslationContentDto> apiResult = ApiResult.<TranslationContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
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
        TranslationPayloadDto dto = getObjectMapper().convertValue(dao,TranslationPayloadDto.class);

//        dto.getDialects().forEach(d-> getDialectUrl(d.getSku()));
//        dto.getContent().setUrl(getTranslationContentUrl(dto.getSku()));
//        dto.getTraits().forEach(x-> getTranslationTraitUrl(x.getSku()));
//        dto.getSounds().forEach(x-> getScriptUrl(dto.getSku()));

        ApiResult<TranslationPayloadDto> apiResult = ApiResult.<TranslationPayloadDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationPayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return null;
    }


    @PutMapping("script")
    public ResponseEntity<ApiResult<Collection<LanguageDto>>> update(@RequestBody DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<Language> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer language = getNumeric(row,request.getSheet().getLanguage());
                Integer script = getNumeric(row,request.getSheet().getScript());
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
    public ResponseEntity<ApiResult<LanguageDao>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageDao>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

}
