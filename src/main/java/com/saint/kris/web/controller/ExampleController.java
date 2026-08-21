package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.TextDto;
import com.saint.kris.entity.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("example")
@Slf4j
public class ExampleController extends WordApi<Example, Text, Content, Payload,Trait> {


    public ExampleController(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        return null;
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

    @GetMapping("text/{identifier}")
    @Override
    public ResponseEntity<ApiResult<Text>> fetchText(@PathVariable(name = "identifier") UUID sku) {
        return null;
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{identifier}")
    @Override
    public ResponseEntity<ApiResult<Content>> fetchContent(@PathVariable(name = "identifier")UUID sku) {
        return null;
    }

    @PostMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }

    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<Content>>> fetchContents(Collection<UUID> skus, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @GetMapping("payload/{identifier}")
    @Override
    public ResponseEntity<ApiResult<Payload>> fetchPayload(@PathVariable(name = "identifier") UUID sku) {
        return null;
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<Collection<Payload>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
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

    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<Trait>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        return null;
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<Trait>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects) {
        return null;
    }
}
