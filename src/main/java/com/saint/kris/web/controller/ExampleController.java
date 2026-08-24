package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.dao.TextDao;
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

    public ExampleController(NumericalConverter numericalConverter, ObjectMapper objectMapper, ExampleService service, ModelMapper modelMapper, ExampleContentService contentService, ExampleTextService textService, ExamplePayloadService payloadService, ExampleTraitService traitService) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.modelMapper = modelMapper;
        this.contentService = contentService;
        this.textService = textService;
        this.payloadService = payloadService;
        this.traitService = traitService;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Example>  results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            Example result = service.add(word.getOrdinal(),word.getScript(), word.getText());
            Content content = contentService.update(word.getOrdinal(),word.getText(),word.getScript(),word.getLanguage(),word.getDialect());
            results.add(result);
        }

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
        dto.getDefinitions().forEach(x-> x.setUrls(Set.of(getWordUrl(x.getSku()),getDefinitionUrl(x.getSku()))));

        //dto.getPayloads().forEach(x-> Set.of(getTranslationPayloadUrl(x.getSku()),getWordPayloadUrl(x.getSku())));

        ApiResult<ExampleDto> apiResult = ApiResult.<ExampleDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<ExampleDto>>> fetchAll(@RequestParam(name = "page",required = false) Integer page,
                                                                   @RequestParam(name = "size",required = false) Integer size, Set<String> scripts,
                                                                   @RequestParam(name = "identifiers",required = false) Set<String> identifiers) {

        size = size < 1? 50:size;
        Page<ExampleDao> dao;
        if(!CollectionUtils.isEmpty(scripts) && !CollectionUtils.isEmpty(identifiers)){
            List<UUID> skus = identifiers.stream().map(UUID::fromString).toList();
            List<UUID> scriptskus = scripts.stream().map(UUID::fromString).toList();
            dao = service.fetchByIdentifierSkusAndScripts(skus,scriptskus,page,size);
        }else if(CollectionUtils.isEmpty(scripts) && !CollectionUtils.isEmpty(identifiers)){
            List<UUID> skus = identifiers.stream().map(UUID::fromString).toList();
            dao = service.fetchAllByIdentifierSkus(skus);
        }
        else if(!CollectionUtils.isEmpty(scripts)){
            List<UUID> ids = scripts.stream().map(UUID::fromString).toList();
            dao = service.fetchAll(page, size,ids);
        }else{
            dao = service.fetchAll(page, size);
        }

        List<ExampleDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(ExampleDto item: dto){
            item.setUrls(Set.of(getExampleUrl(item.getSku()),getWordUrl(item.getSku())));
            item.getTexts().forEach(x-> x.setUrls(Set.of(getExampleTextUrl(x.getSku()),getWordUrl(x.getSku()))));

            item.getTranslations().forEach(x-> x.setUrls(Set.of(getWordUrl(x.getSku()),getTranslationUrl(x.getSku()))));
            item.getDefinitions().forEach(x-> x.setUrls(Set.of(getWordUrl(x.getSku()),getDefinitionUrl(x.getSku()))));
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

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
           @RequestParam(name = "scripts",required = false) Set<UUID> scripts) {
        Collection<ExampleTextDao> dao;
        if(CollectionUtils.isEmpty(identifiers) && CollectionUtils.isEmpty(scripts)){
            dao = textService.fetchAll();
        }
        if(!CollectionUtils.isEmpty(identifiers) && !CollectionUtils.isEmpty(scripts)){
            dao = textService.fetch(identifiers,scripts);
        }
        if(CollectionUtils.isEmpty(scripts)){
            dao = textService.fetch(identifiers);
        }else{
           // dao = textService.f
        }
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ExampleContentDto>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExampleContentDto>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ExamplePayloadDto>> fetchPayload(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExamplePayloadDto>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return null;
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

    @Override
    public ResponseEntity<ApiResult<ExampleTraitDto>> fetchTrait(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ExampleTraitDto>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }

}
