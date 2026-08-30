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
import com.saint.kris.web.api.ExampleApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("example")
@Slf4j
public class ExampleController extends ExampleApi {
    private final ExampleService service;
    private final ModelMapper modelMapper;
    private final ExampleContentService contentService;
    private final ExampleTextService textService;
    private final ExamplePayloadService payloadService;
    private final ExampleTraitService traitService;

    private final WordControllerFacade<Example, ExampleDao, ExampleText, ExampleTextDao,
            ExampleContent, ExampleContentDao,
            ExamplePayload, ExamplePayloadDao,
            ExampleTrait, ExampleTraitDao> facade;


    public ExampleController(NumericalConverter numericalConverter,
                             ObjectMapper objectMapper, ExampleService service,
                             ModelMapper modelMapper,
                             ExampleContentService contentService,
                             ExampleTextService textService,
                             ExamplePayloadService payloadService, ExampleTraitService traitService) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.modelMapper = modelMapper;
        this.contentService = contentService;
        this.textService = textService;
        this.payloadService = payloadService;
        this.traitService = traitService;
        this.facade = new WordControllerFacade<>(service,textService,contentService, payloadService, traitService);
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Example>  results = facade.add(models);

        List<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleDto>> fetch(@PathVariable(name = "identifier") UUID identifier) {
        ExampleDao dao = service.fetch(identifier).orElseThrow();

        ExampleDto dto = getObjectMapper().convertValue(dao,ExampleDto.class);

        dto.getTexts().forEach(x-> x.setUrls(Set.of(getWordTextUrl(x.getSku()),getExampleUrl(x.getSku()))));
        dto.getDefinition().setUrls(Set.of(getWordUrl(dto.getDefinition().getSku()),getDefinitionUrl(dto.getDefinition().getSku())));

        //dto.getPayloads().forEach(x-> Set.of(getTranslationPayloadUrl(x.getSku()),getWordPayloadUrl(x.getSku())));

        ApiResult<ExampleDto> apiResult = ApiResult.<ExampleDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<ExampleDto>>> fetchAll(@RequestParam(name = "page",required = false,defaultValue = "0") Integer page,
                                                                   @RequestParam(name = "size",required = false, defaultValue = "30") Integer size,
                                                                      @RequestParam(name = "scripts",required = false)   Set<String> scripts,
                                                                   @RequestParam(name = "identifiers",required = false) Set<String> identifiers,
                                                                      @RequestParam(required = false,name = "rows") Set<Integer> rows
    ) {

        size = size < 1? 50:size;
        Page<ExampleDao> dao = facade.fetchAll(page,size,identifiers,scripts);

        List<ExampleDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(ExampleDto item: dto){
            item.setUrls(Set.of(getExampleUrl(item.getSku()),getWordUrl(item.getSku())));
            item.getTexts().forEach(x-> x.setUrls(Set.of(getExampleTextUrl(x.getSku()),getWordUrl(x.getSku()))));

            //item.getTranslations().forEach(x-> x.setUrls(Set.of(getWordUrl(x.getSku()),getTranslationUrl(x.getSku()))));
            item.getDefinition().setUrls(Set.of(getWordUrl(item.getDefinition().getSku()),getDefinitionUrl(item.getDefinition().getSku())));
            //item.getPayloads().forEach(x-> Set.of(getExamplePayloadUrl(x.getSku()),getWordPayloadUrl(x.getSku())));
            item.getImages().forEach(x-> Set.of(getMediumUrl(x.getSku()),getImageUrl(x.getSku())));
        }

        Page<ExampleDto> pages = new PageImpl<>(dto);
        PagedModel<ExampleDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<ExampleDto>> apiResult = ApiResult.<PagedModel<ExampleDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("text/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleTextDto>> fetchText(@PathVariable(name = "identifier") UUID sku) {
        ExampleTextDao dao = textService.fetch(sku).orElseThrow();
        ExampleTextDto dto = getObjectMapper().convertValue(dao,ExampleTextDto.class);

        dto.setUrls(Set.of(getWordTextUrl(dto.getSku()),getExampleTextUrl(dto.getSku())));
        dto.getScript().setUrls(Set.of(getWordTextUrl(dto.getScript().getSku()),getScriptUrl(dto.getScript().getSku())));
        dto.getWord().setUrls(Set.of(getWordUrl(dto.getWord().getSku()),getExampleUrl(dto.getWord().getSku())));
        dto.getContents().forEach(x-> x.setUrls(Set.of(getWordContentUrl(x.getSku()),getExampleContentUrl(x.getSku()))));

        ApiResult<ExampleTextDto> apiResult = ApiResult.<ExampleTextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ExampleTextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<ExampleTextDto>>> fetchTexts(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
           @RequestParam(name = "scripts",required = false) Set<UUID> scripts) {
        Collection<ExampleTextDao> dao;
        if(!CollectionUtils.isEmpty(identifiers) && !CollectionUtils.isEmpty(scripts)){
            dao = textService.fetch(identifiers,scripts);
        }
        if(CollectionUtils.isEmpty(scripts)){
            dao = textService.fetch(identifiers);
        }
        if(CollectionUtils.isEmpty(identifiers)){
            dao = textService.fetchByScriptSkus(scripts);
        }else{
           dao = textService.fetchAll();
        }

        List<ExampleTextDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        dto.forEach(x-> {
            x.setUrls(Set.of(getWordTextUrl(x.getSku()),getExampleTextUrl(x.getSku())));
            x.getContents().forEach(c-> c.setUrls(Set.of(getWordContentUrl(c.getSku()),getExampleTextUrl(c.getSku()))));
            x.getScript().setUrls(Set.of(getWordUrl(x.getScript().getSku()),getScriptUrl(x.getScript().getSku())));
            x.getWord().setUrls(Set.of(getWordUrl(x.getWord().getSku()),getExampleUrl(x.getWord().getSku())));
        });

        ApiResult<Collection<ExampleTextDto>> apiResult = ApiResult.<Collection<ExampleTextDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExampleTextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleContentDto>> fetchContent(@PathVariable(name = "identifier") UUID sku) {
        ExampleContentDao dao = contentService.fetch(sku).orElseThrow();

        ExampleContentDto dto = getObjectMapper().convertValue(dao, ExampleContentDto.class);

        dto.setUrls(Set.of(getWordContentUrl(dto.getSku()),getScriptContentUrl(dto.getSku())));
        dto.getText().setUrls(Set.of(getWordTextUrl(dto.getText().getSku()),getScriptTextUrl(dto.getText().getSku())));
        dto.getPayloads().forEach(x-> x.setUrls(Set.of(getWordPayloadUrl(x.getSku()),getExamplePayloadUrl(x.getSku()))));
        dto.getLanguages().forEach(x->x.setUrls(Set.of(getLanguageUrl(x.getSku()),getWordUrl(x.getSku()))));

        ApiResult<ExampleContentDto> apiResult = ApiResult.<ExampleContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ExampleContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @PostMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<ExampleContent> results = facade.addContents(models);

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

    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<ExampleContentDto>>> fetchContents(
            @RequestParam(value = "identifiers",required = false) Collection<UUID> identifiers,
            @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
            @RequestParam(name = "languages",required = false) Set<UUID> languages
    ) {

        Collection<ExampleContentDao> dao;
        if(CollectionUtils.isEmpty(identifiers) && CollectionUtils.isEmpty(scripts) && CollectionUtils.isEmpty(languages)){
            dao = contentService.fetchAll();
        }
        else  if(CollectionUtils.isEmpty(scripts) && CollectionUtils.isEmpty(languages)){
            dao = contentService.fetch(identifiers);
        }
        else if(CollectionUtils.isEmpty(languages)){
            dao = contentService.fetchBySkuAndScripts(identifiers,scripts);
        }else if(CollectionUtils.isEmpty(scripts)){
            dao = contentService.fetchBySkuAndLanguages(identifiers,languages);
        }else{
            dao = contentService.fetchBySkuScriptsAndLanguages(identifiers, scripts,languages);
        }
        Collection<ExampleContentDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );
        var apiResult = ApiResult.<Collection<ExampleContentDto>>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExampleContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @GetMapping("payload/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExamplePayloadDto>> fetchPayload(@PathVariable(name = "identifier") UUID sku) {
        ExamplePayloadDao dao = payloadService.fetch(sku).orElseThrow();
        // TranslationPayloadDto dto = getObjectMapper().convertValue(dao, TranslationPayloadDto.class);

        ExamplePayloadDto dto = getObjectMapper().convertValue(
                dao,
                ExamplePayloadDto.class
        );
        dto.setUrls(Set.of(getWordPayloadUrl(dto.getSku()),getTranslationPayloadUrl(dto.getSku())));
        dto.setUrls(Set.of(getTranslationPayloadUrl(dto.getSku()),getWordPayloadUrl(dto.getSku())));
        dto.getContent().setUrls(Set.of(getTranslationContentUrl(dto.getContent().getSku()),getWordContentUrl(dto.getSku())));
        dto.getTraits().forEach(trait -> trait.setUrls(Set.of(getWordTraitUrl(trait.getSku()),
                getExampleTraitUrl(trait.getSku()))));

        ApiResult<ExamplePayloadDto> apiResult = ApiResult.<ExamplePayloadDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ExamplePayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<Collection<ExamplePayloadDto>>> fetchPayloads(
            @RequestParam(name = "identifiers",required = false) Collection<UUID> skus,
            @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
            @RequestParam(name = "languages",required = false) Set<UUID> languages,
            @RequestParam(name = "dialects",required = false) Set<UUID> dialects
    ) {
        Collection<ExamplePayloadDao> dao;
        if(!CollectionUtils.isEmpty(dialects) && !CollectionUtils.isEmpty(skus)){
            dao = payloadService.fetch(skus,dialects);
        }else if(CollectionUtils.isEmpty(dialects)){
            dao = payloadService.findAllProjectedBySkuIn(skus);
        } else if(CollectionUtils.isEmpty(skus)){
            dao = payloadService.fetchAllByDialects(dialects);
        }else{
            dao = payloadService.findAllProjectedBy();
        }

        Collection<ExamplePayloadDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        dto.forEach(x->{
            x.setUrls(Set.of(getWordUrl(x.getSku()),getExamplePayloadUrl(x.getSku())));
            x.getTraits().forEach(t-> t.setUrls(Set.of(getWordTraitUrl(t.getSku()),getExampleTraitUrl(t.getSku()))));
            x.getContent().setUrls(Set.of(getWordContentUrl(x.getContent().getSku()),getExampleContentUrl(x.getSku())));
            x.getDialects().forEach(d-> d.setUrls(Set.of(getWordUrl(d.getSku()),getDialectUrl(d.getSku()))));
        });


        ApiResult<Collection<ExamplePayloadDto>> apiResult = ApiResult.<Collection<ExamplePayloadDto>>builder()
                .payload(dto)
                .build();


        return ResponseEntity.ok(apiResult);
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<ExampleDto>>> update(DocumentRequest request) {
        return null;
    }

    @PostMapping("image")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @PostMapping("sound")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleTraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        ExampleTraitDao dao = traitService.fetch(sku).orElseThrow();

        ExampleTraitDto dto = getObjectMapper().convertValue(
                dao,
                ExampleTraitDto.class
        );


        dto.setUrls(Set.of(getTranslationTraitUrl(dto.getSku())));
        dto.getPayload().setUrls(Set.of(getTranslationPayloadUrl(dto.getPayload().getSku())));

        var apiResult =  ApiResult.<ExampleTraitDto>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ExampleTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<ExampleTraitDto>>> fetchTraits(
            @RequestParam(name = "identifiers",required = false) List<UUID> identifiers,
            @RequestParam(name = "dialects",required = false) List<UUID> dialects
            ) {
        Collection<ExampleTraitDao> dao;

        if(CollectionUtils.isEmpty(identifiers) && CollectionUtils.isEmpty(dialects)){
            dao = traitService.fetch();
        }else if(CollectionUtils.isEmpty(dialects)){
            dao = traitService.fetch(identifiers);
        }else{
            dao = traitService.fetchByIdentifersAndDialects(identifiers,dialects);
        }

        List<ExampleTraitDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        dto.forEach(x->{
            x.setUrls(Set.of(getTranslationTraitUrl(x.getSku())));
            x.getPayload().setUrls(Set.of(getWordPayloadUrl(x.getPayload().getSku()),getTranslationPayloadUrl(x.getPayload().getSku())));
        });

        var apiResult =  ApiResult.<Collection<ExampleTraitDto>>builder()
                .success(true)
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExampleTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }

    @GetMapping("trait/{identifier}/example")
    public ResponseEntity<ApiResult<ExampleDto>> fetchByTranslationTrait(@PathVariable(name = "identifier") UUID identifier) {
        ExampleDao dao = service.fetchByTrait(identifier).orElse(null);


        ExampleDto dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );


        ApiResult<ExampleDto> apiResult = ApiResult.<ExampleDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @PostMapping("definition")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> definition(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);


        Collection<Example> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            WordMetadata reference = model.getReference();
            Example result = service.definition(word.getOrdinal(),reference.getOrdinal());
            results.add(result);
        }
//
//        List<IdentifierDto> dto = getObjectMapper().convertValue(
//                results,
//                new TypeReference<>() {
//                }
//        );


        Collection<IdentifierDto> dto = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );


        dto.forEach(x->{
            x.setUrls(Set.of(getWordTraitUrl(x.getSku()),getDefinitionTraitUrl(x.getSku())));

        });

        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

}
