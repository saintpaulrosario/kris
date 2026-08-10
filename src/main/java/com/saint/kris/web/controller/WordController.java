package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.PayloadService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.data.domain.*;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.support.PageableUtils;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("word")
public class WordController extends WordApi<WordDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    private final WordService service;
    private final TextService textService;
    private final ContentService contentService;
    private final PayloadService payloadService;

    public WordController(NumericalConverter numericalConverter, ObjectMapper objectMapper, WordService service, TextService textService, ContentService contentService, PayloadService payloadService) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<WordDto>> fetch(@PathVariable UUID sku) {
        WordDao dao = service.fetch(sku).orElseThrow();

        WordDto dto = getObjectMapper().convertValue(dao, WordDto.class);

        String uri = getWordUrl(dto.getSku());
        dto.setUrl(uri);

        dto.getTexts().forEach(text -> {
            text.setUrl(getWordTextUrl(text.getSku()));
        });

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<PayloadDto>>> addSound(DocumentRequest request) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                   @RequestParam(defaultValue = "10") Integer size) {
        Page<WordDao> results = service.fetchAll(page, size);
        List<WordDao> dao = results.getContent();

        List<WordDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        for (WordDto item : dto) {
            String url = getWordUrl(item.getSku());
            item.setUrl(url);

            item.getTexts().forEach(text -> {
                String textUrl = getWordTextUrl(item.getSku());
                text.setUrl(textUrl);
            });
        }

        Page<WordDto> pages = new PageImpl<>(dto);
        PagedModel<WordDto> pagedModel = new PagedModel<>(pages);


        ApiResult<PagedModel<WordDto>> apiResult = ApiResult.<PagedModel<WordDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<PagedModel<TextDto>>> fetchAllTexts(Integer page, Integer size) {
        return null;
    }

    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<PagedModel<ContentDto>>> fetchAllContents(Integer page, Integer size) {
        return null;
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<PagedModel<ContentDto>>> fetchAllPayloads(Integer page, Integer size) {
        return null;
    }

    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(@PathVariable UUID sku) {
        TextDao dao = textService.fetch(sku).orElseThrow();
        TextDto dto = getObjectMapper().convertValue(dao, TextDto.class);
        dto.setUrl(getWordTextUrl(dto.getSku()));
        dto.getWord().setUrl(getWordUrl(dto.getWord().getSku()));

        var apiResult = ApiResult.<TextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(@PathVariable UUID sku) {
        ContentDao dao = contentService.fetch(sku).orElseThrow();
        ContentDto dto = getObjectMapper().convertValue(dao, ContentDto.class);
        dto.setUrl(getWordContentUrl(dto.getSku()));

        var apiResult = ApiResult.<ContentDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(@PathVariable UUID sku) {
        PayloadDao dao = payloadService.fetch(sku).orElseThrow();
        PayloadDto dto = getObjectMapper().convertValue(dao, PayloadDto.class);

        dto.setUrl(getWordPayloadUrl(dto.getSku()));

        var apiResult = ApiResult.<PayloadDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> update(DocumentRequest request) {
        return null;
    }


    @GetMapping("/detail")
    public ResponseEntity<ApiResult<PagedModel<DetailDto>>> fetchDetails(
            @RequestParam(defaultValue = "0", name = "page") Integer page,
            @RequestParam(defaultValue = "100") Integer size,
            @RequestHeader(defaultValue = "scripts",required = false) List<UUID> scripts,
            @RequestHeader(name = "languages",required = false) List<UUID> languages,
            @RequestHeader(name = "dialects",required = false) List<UUID> dialects

    ) {

        if (ObjectUtils.isEmpty(scripts)) {
            scripts = new ArrayList<>();
        }

        if (ObjectUtils.isEmpty(languages)) {
            scripts = new ArrayList<>();
        }

        if (ObjectUtils.isEmpty(dialects)) {
            scripts = new ArrayList<>();
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<IdentifierDao> dao = service.getAllProjectedBy(pageable);
        List<DetailDto> results = new ArrayList<>();
        for (IdentifierDao identifier : dao.getContent()) {
            var detailDtoBuilder = DetailDto.builder().word(identifier.getSku());

            List<AttributeDto> attributesDto = new ArrayList<>();
            for (UUID scriptId : scripts) {
                var attributeDtoBuilder = AttributeDto.builder().script(scriptId);
                Text text = Text.textBuilder()
                        .word(Translation.builder()
                                .sku(identifier.getSku())
                                .build())

                        .script(Script.builder()
                                .sku(scriptId)
                                .build())
                        .build();

                Collection<IdentifierDao> textDao = textService.findAllProjectedBy(Example.of(text));

                for (IdentifierDao textId : textDao) {
                    attributeDtoBuilder.text(textId.getSku());

                    for (UUID langId : languages) {
                        attributeDtoBuilder.language(langId);

                        Content content = Content.contentBuilder().text(text)
                                .languages(List.of(Language.builder()
                                                .sku(langId)
                                        .build()))
                                .build();

                        Collection<IdentifierDao> contentDao = contentService.fetchAll(Example.of(content));

                        for(IdentifierDao contentId: contentDao){
                            for(UUID dialectId: dialects){
                                attributeDtoBuilder.dialect(dialectId);
                                Payload payload = Payload.payloadBuilder()
                                        .content(content)
                                        .dialects(List.of(Dialect.builder()
                                                .build()))
                                        .build();

                                Collection<IdentifierDao> payloadDao = payloadService.fetchAll(Example.of(payload));

                                for(IdentifierDao payloadId: payloadDao){
                                    attributeDtoBuilder.text(payloadId.getSku());
                                }
                            }
                        }

                    }
                }
               attributesDto.add(attributeDtoBuilder.build());
            }
            var detailDao = detailDtoBuilder.attributes(attributesDto).build();
            results.add(detailDao);
        }

        Page<DetailDto> pages = new PageImpl(results,pageable,results.size());
        PagedModel<DetailDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<DetailDto>> apiResult = ApiResult.<PagedModel<DetailDto>>builder()
                .payload(pagedModel)
                .build();
        return ResponseEntity.ok(apiResult);
    }
}