package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.LanguageApi;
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
public class LanguageController extends LanguageApi {
    private final LanguageService service;
    private final LanguageTextService textService;
    private final LanguageContentService contentService;
    private final LanguagePayloadService payloadService;
    private final LanguageTraitService traitService;
    private final ModelMapper modelMapper;

    private WordControllerFacade<Language, LanguageDao, LanguageText, LanguageTextDao,
            LanguageContent,LanguageContentDao,
            LanguagePayload,LanguagePayloadDao,
            LanguageTrait, LanguageTraitDao> facade;
    public LanguageController(NumericalConverter numericalConverter, ObjectMapper objectMapper,
                              LanguageService service, LanguageTextService textService,
                              LanguageContentService contentService,
                              LanguagePayloadService payloadService, LanguageTraitService traitService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.traitService = traitService;
        this.modelMapper = modelMapper;

        this.facade = new WordControllerFacade<>(service,textService,contentService, payloadService, traitService);
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Language> results = facade.add(models);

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
                                                                       @RequestHeader(required = false,name = "identifiers") Set<String> identifiers,
                                                                       @RequestParam(required = false,name = "rows") Set<Integer> rows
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


    @GetMapping("text/{identifier}")
    @Override
    public ResponseEntity<ApiResult<LanguageTextDto>> fetchText(@PathVariable(name = "identifier") UUID sku) {
        LanguageTextDao dao = textService.fetch(sku).orElseThrow();
        LanguageTextDto dto = getObjectMapper().convertValue(dao,LanguageTextDto.class);

        dto.setUrls(Set.of(getLanguageTextUrl(dto.getSku()),getWordTextUrl(dto.getSku())));
        dto.getContents().forEach(c-> c.setUrls(Set.of(getLanguageContentUrl(c.getSku()),getWordContentUrl(c.getSku()))));
        dto.getWord().setUrls(Set.of(getLanguageUrl(dto.getSku()),getWordUrl(dto.getSku())));
        dto.getScript().setUrls(Set.of(getScriptUrl(dto.getScript().getSku()),getWordUrl(dto.getScript().getSku())));

        ApiResult<LanguageTextDto> apiResult = ApiResult.<LanguageTextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<LanguageTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageTextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }


    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<LanguageContentDto>> fetchContent(@PathVariable UUID sku) {
        LanguageContentDao dao = contentService.fetch(sku).orElseThrow();
        LanguageContentDto dto = getObjectMapper().convertValue(dao,LanguageContentDto.class);

        dto.getLanguages().forEach(l-> l.setUrls(Set.of(getLanguageUrl(l.getSku()),getWordUrl(l.getSku()))));
        dto.getText().setUrls(Set.of(getLanguageTextUrl(dto.getText().getSku()),getWordTextUrl(dto.getText().getSku())));

        ApiResult<LanguageContentDto> apiResult = ApiResult.<LanguageContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<LanguageContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }


    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<LanguagePayloadDto>> fetchPayload(@PathVariable UUID sku) {
        LanguagePayloadDao dao = payloadService.fetch(sku).orElseThrow();
        LanguagePayloadDto dto = getObjectMapper().convertValue(dao,LanguagePayloadDto.class);

//        dto.getDialects().forEach(d-> getDialectUrl(d.getSku()));
//        dto.getContent().setUrl(getTranslationContentUrl(dto.getSku()));
//        dto.getTraits().forEach(x-> getTranslationTraitUrl(x.getSku()));
//        dto.getSounds().forEach(x-> getScriptUrl(dto.getSku()));

        ApiResult<LanguagePayloadDto> apiResult = ApiResult.<LanguagePayloadDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguagePayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguagePayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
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
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguageTraitDto>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<LanguageTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }


    @Override
    public ResponseEntity<ApiResult<Collection<LanguageTraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<LanguageTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }
}
