package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.ExampleApi;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("example")
@Slf4j
public class ExampleController extends ExampleApi {
    private final ExampleService service;
    private final ModelMapper modelMapper;
    private final ContentService contentService;
    private final TextService textService;
    private final PayloadService payloadService;
    private final TranslationTraitService traitService;

    public ExampleController(NumericalConverter numericalConverter, ObjectMapper objectMapper, ExampleService service, ModelMapper modelMapper, ContentService contentService, TextService textService, PayloadService payloadService, TranslationTraitService traitService) {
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
    public ResponseEntity<ApiResult<Example>> fetch(@PathVariable(name = "identifier") UUID identifier) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<Example>>> fetchAll(@RequestParam(name = "page",required = false) Integer page,
                                                                   @RequestParam(name = "size",required = false) Integer size, Set<String> scripts,
                                                                   @RequestParam(name = "identifiers",required = false) Set<String> identifiers) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ExampleTextDto>> fetchText(UUID sku) {
        return null;
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection<UUID> identifiers, Set<UUID> scripts) {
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
    public ResponseEntity<ApiResult<Collection<Example>>> update(DocumentRequest request) {
        return null;
    }

    @PostMapping("image")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @PostMapping("sound")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addSound(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addDefinition(DocumentRequest request) {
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
