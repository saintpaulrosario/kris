package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.DefinitionContent;
import com.saint.kris.entity.Translation;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("definition")
public class DefinitionController extends WordApi<DefinitionDto, TextDto, ContentDto, PayloadDto, TraitDto> {
    private final DefinitionService service;
    private final TextService textService;
    private final DefinitionContentService contentService;
    private final PayloadService payloadService;
    private final TranslationService translationService;
    private final ModelMapper modelMapper;
    public DefinitionController(NumericalConverter numericalConverter, ObjectMapper objectMapper,
                                DefinitionService service, TextService textService,
                                DefinitionContentService contentService, PayloadService payloadService,
                                TranslationService translationService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.translationService = translationService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody @Valid DocumentRequest request) {
       Collection<WordModel> models = getModels(request);
        Collection<Definition>  results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            Definition result = service.add(word.getOrdinal(),word.getScript(), word.getText());
           DefinitionContent content = contentService.update(word.getOrdinal(),word.getText(),word.getScript(),word.getLanguage(),word.getDialect());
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
    public ResponseEntity<ApiResult<DefinitionDto>> fetch(@PathVariable(name = "identifier") UUID identifier) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<DefinitionDto>>> fetchAll(Integer page, Integer size, List<String> scripts) {
        return null;
    }

    @GetMapping("text/{identifier}")
    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(@PathVariable("identifier") UUID sku) {
        return null;
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
            @RequestParam(name = "scripts",required = false) Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(@PathVariable(name = "identifier") UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> skus,
           @RequestParam(name = "scripts",required = false) Set<UUID> Scripts,
           @RequestParam(name = "languages",required = false) Set<UUID> languages) {
        return null;
    }

    @GetMapping("payload/{identifier}")
    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(@PathVariable(name = "identifier") UUID sku) {
        return null;
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<Collection<PayloadDto>>> fetchPayloads(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> skus,
           @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
           @RequestParam(name = "languages",required = false) Set<UUID> languages,
           @RequestParam(name = "dialects",required = false) Set<UUID> dialects) {
        return null;
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionDto>>> update(DocumentRequest request) {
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
        throw new RuntimeException("operation not available");
    }


}
