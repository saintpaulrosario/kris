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
import com.saint.kris.service.facade.MediumServiceFacade;
import com.saint.kris.service.facade.WordServiceFacade;
import com.saint.kris.web.api.TranslationApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("translation")
@Slf4j
public class TranslationController extends TranslationApi {
    private final TranslationService translationService;
    private final TranslationPayloadService payloadService;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final TranslationTraitService traitService;
    private final MediumServiceFacade<Image, ImageDao> imageService;
    private final ModelMapper modelMapper;

    private final WordControllerFacade<Translation, TranslationDao,
            TranslationText, TranslationTextDao,
            TranslationContent, TranslationContentDao,
            TranslationPayload,TranslationPayloadDao,
            TranslationTrait, TranslationTraitDao> facade;

    public TranslationController(NumericalConverter numericalConverter, ObjectMapper objectMapper, TranslationService translationService, TranslationPayloadService payloadService, TranslationTextService textService, TranslationContentService contentService, TranslationTraitService traitService, MediumServiceFacade<Image, ImageDao> imageService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.translationService = translationService;
        this.payloadService = payloadService;
        this.textService = textService;
        this.contentService = contentService;
        this.traitService = traitService;
        this.imageService = imageService;
        this.modelMapper = modelMapper;
        this.facade = new WordControllerFacade<>(translationService,textService,contentService,payloadService, traitService);
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Translation> results =  facade.add(models);

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrls(Set.of(getTranslationUrl(dto.getSku()),
                    getWordUrl(dto.getSku())));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationDto>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "100") Integer size,
            @RequestParam(required = false,name = "scripts") Set<String> scripts,
            @RequestParam(required = false,name = "identifiers") Set<String> identifiers,
            @RequestParam(required = false,name = "rows") Set<Integer> rows

    ) {
        Page<TranslationDao> dao = facade.fetchAll(page,size,identifiers,scripts);
        List<TranslationDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(TranslationDto item: dto){
            item.setUrls(Set.of(getTranslationUrl(item.getSku()),getWordUrl(item.getSku())));
            item.getTexts().forEach(x-> x.setUrls(Set.of(getTranslationUrl(x.getSku()),getWordUrl(x.getSku()))));
        }

        Page<TranslationDto> pages = new PageImpl<>(dto);
        PagedModel<TranslationDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<TranslationDto>> apiResult = ApiResult.<PagedModel<TranslationDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationDto>> fetch(
            @PathVariable UUID sku
    ) {
        TranslationDao dao = translationService.fetch(sku).orElseThrow();

        TranslationDto dto = getObjectMapper().convertValue(dao, TranslationDto.class);

        dto.setUrls(Set.of(getTranslationUrl(dto.getSku()),getWordUrl(dto.getSku())));

        dto.getTexts().forEach(text -> text.setUrls(Set.of(getTranslationTextUrl(text.getSku()),getWordTextUrl(text.getSku()))));

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<TranslationDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }



    @GetMapping("text/{sku}")
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku){
        TranslationTextDao dao = textService.fetch(sku).orElseThrow();


        TranslationTextDto dto = getObjectMapper().convertValue(dao, TranslationTextDto.class);
        dto.setUrls(Set.of(getTranslationTextUrl(dto.getSku()),getWordTextUrl(dto.getSku())));

        dto.getWord().setUrls(Set.of(getTranslationUrl(dto.getSku()),getWordTextUrl(dto.getSku())));

        dto.getContents().forEach(content-> content.setUrls(Set.of(getTranslationContentUrl(content.getSku()),
                getWordContentUrl(content.getSku()))));

        var apiResult = ApiResult.<TranslationTextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationTextDto>>> fetchTexts(Collection<UUID> skus, Set<UUID> scripts) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }


    @GetMapping("content/{sku}")
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {

        TranslationContentDao dao = contentService.fetch(sku).orElseThrow();
        TranslationContentDto dto = getObjectMapper().convertValue(dao, TranslationContentDto.class);
        dto.setUrls(Set.of(getTranslationContentUrl(dto.getSku()),getWordContentUrl(dto.getSku())));
        dto.getPayloads().forEach(payload -> payload.setUrls(Set.of(getTranslationPayloadUrl(payload.getSku()),
                getWordPayloadUrl(payload.getSku()))));

        ApiResult<TranslationContentDto> apiResult = ApiResult.<TranslationContentDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @PostMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<TranslationContent> results = facade.addContents(models);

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
    public ResponseEntity<ApiResult<Collection<TranslationContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @GetMapping("payload/{sku}")
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayload(@PathVariable UUID sku) {

        TranslationPayloadDao dao = payloadService.fetch(sku).orElseThrow();
       // TranslationPayloadDto dto = getObjectMapper().convertValue(dao, TranslationPayloadDto.class);

        TranslationPayloadDto dto = getObjectMapper().convertValue(
                dao,
                TranslationPayloadDto.class
        );
        dto.setUrls(Set.of(getWordPayloadUrl(dto.getSku()),getTranslationPayloadUrl(dto.getSku())));
        dto.setUrls(Set.of(getTranslationPayloadUrl(dto.getSku()),getWordPayloadUrl(dto.getSku())));
        dto.getContent().setUrls(Set.of(getTranslationContentUrl(dto.getContent().getSku()),getWordContentUrl(dto.getSku())));
        dto.getTraits().forEach(trait -> trait.setUrls(Set.of(getWordTraitUrl(trait.getSku()),getTranslationTraitUrl(trait.getSku()))));

        ApiResult<TranslationPayloadDto> apiResult = ApiResult.<TranslationPayloadDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @PostMapping("type")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Translation> results = facade.addType(models);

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
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<Collection<TranslationPayloadDto>>> fetchPayloads(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> skus,
          @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
           @RequestParam(name = "languages",required = false) Set<UUID> languages,
           @RequestParam(name = "dialects",required = false) Set<UUID> dialects
    ) {

        Collection<TranslationPayloadDao> dao;
        if(!CollectionUtils.isEmpty(dialects) && !CollectionUtils.isEmpty(skus)){
            dao = payloadService.fetch(skus,dialects);
        }else if(CollectionUtils.isEmpty(dialects)){
            dao = payloadService.findAllProjectedBySkuIn(skus);
        } else if(CollectionUtils.isEmpty(skus)){
            dao = payloadService.fetchAllByDialects(dialects);
        }else{
            dao = payloadService.findAllProjectedBy();
        }

                Collection<TranslationPayloadDto> dto = modelMapper.map(
                        dao,
                        new TypeToken<Collection<TranslationPayloadDto>>() {}.getType()
                );


        ApiResult<Collection<TranslationPayloadDto>> apiResult = ApiResult.<Collection<TranslationPayloadDto>>builder()
                .payload(dto)
                .build();


        return ResponseEntity.ok(apiResult);
    }


    @Override
    public ResponseEntity<ApiResult<Collection<TranslationDto>>> update(DocumentRequest request) {
        return null;
    }

    @Override
    @PostMapping("image")
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Translation> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage());

                Translation word =  translationService.addImage(ordinal,imageOrdinal);
                results.add(word);
            }
        }


        Collection<IdentifierDto> dto = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );


        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                .payload(dto)
                .build();



        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    @PostMapping("trait/audio")
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<TranslationPayload> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getOrdinal());
                Integer sound = getNumeric(row,request.getSheet().getSound());
                Integer dialect = getNumeric(row,request.getSheet().getDialect());

                TranslationPayload dao =  payloadService.addSound(ordinal,dialect,sound);
                results.add(dao);
            }
        }

        Collection<IdentifierDto> dto = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );


        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @PostMapping("definition")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addDefinition(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<Translation> results = facade.addDefinition(models);

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrls(Set.of(getTranslationTraitUrl(dto.getSku()),getWordUrl(dto.getSku())));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<TranslationTraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        TranslationTraitDao dao = traitService.fetch(sku).orElseThrow();

        TranslationTraitDto dto = getObjectMapper().convertValue(
                dao,
                TranslationTraitDto.class
        );


        dto.setUrls(Set.of(getTranslationTraitUrl(dto.getSku())));
        dto.getPayload().setUrls(Set.of(getTranslationPayloadUrl(dto.getPayload().getSku())));

        var apiResult =  ApiResult.<TranslationTraitDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TranslationTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<TranslationTraitDto>>> fetchTraits(
           @RequestParam(name = "identifiers",required = false) List<UUID> identifiers,
           @RequestParam(name = "dialects",required = false) List<UUID> dialects) {

        Collection<TranslationTraitDao> dao;

        if(CollectionUtils.isEmpty(identifiers) && CollectionUtils.isEmpty(dialects)){
            dao = traitService.fetch();
        }else if(CollectionUtils.isEmpty(dialects)){
            dao = traitService.fetch(identifiers);
        }else{
            dao = traitService.fetchByIdentifersAndDialects(identifiers,dialects);
        }

        List<TranslationTraitDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        dto.forEach(x->{
            x.setUrls(Set.of(getTranslationTraitUrl(x.getSku())));
            x.getPayload().setUrls(Set.of(getWordPayloadUrl(x.getPayload().getSku()),getTranslationPayloadUrl(x.getPayload().getSku())));
        });

        var apiResult =  ApiResult.<Collection<TranslationTraitDto>>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }


    @GetMapping("trait/{identifier}/translation")
    public ResponseEntity<ApiResult<TranslationDto>> fetchByTranslationTrait(@PathVariable(name = "identifier") UUID identifier) {
        TranslationDao dao = translationService.fetchByTrait(identifier).orElse(null);


        TranslationDto dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        ApiResult<TranslationDto> apiResult = ApiResult.<TranslationDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @PostMapping("payload/type")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> tyoe(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);

        Collection<TranslationPayload> results = new ArrayList<>();

        for(WordModel model: models){
            WordMetadata word = model.getWord();
            WordMetadata reference = model.getReference();

            TranslationPayload payload = payloadService
                    .addType(word.getOrdinal(),
                            word.getScript(),
                            word.getText(),
                            reference.getOrdinal());

            results.add(payload);
        }

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }
}
