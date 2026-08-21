package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.*;
import com.saint.kris.service.base.WordBaseService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("word")
public class WordController extends WordApi<WordDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    private final WordBaseService services;
    private final ModelMapper modelMapper;

    public WordController(NumericalConverter numericalConverter, ObjectMapper objectMapper, WordBaseService services, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.services = services;
        this.modelMapper = modelMapper;
    }


    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<WordDto>> fetch(@PathVariable UUID sku) {
        WordDao dao = services.getWordService().fetch(sku).orElseThrow();

        WordDto dto = getObjectMapper().convertValue(dao, WordDto.class);

        String uri = getWordUrl(dto.getSku());
//        dto.setUrl(uri);
//
//        dto.getTexts().forEach(text -> {
//            text.setUrl(getWordTextUrl(text.getSku()));
//        });

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDto>builder()
                .payload(dto)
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

    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<TraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        TraitDao dao = services.getTraitService().fetch(sku).orElseThrow();
        TraitDto dto = getObjectMapper().convertValue(dao,TraitDto.class);

        var apiResult = ApiResult.<TraitDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<TraitDto>>> fetchTraits(@RequestParam(name = "identifiers",required = false) List<UUID> identifiers,
                                                                       @RequestParam(name = "dialects",required = false)  List<UUID> dialects) {

        Collection<TraitDao> dao;
        if(CollectionUtils.isEmpty(dialects) && CollectionUtils.isEmpty(identifiers)){
            dao = services.getTraitService().fetch();
        }
       else  if(CollectionUtils.isEmpty(dialects)){
           dao = services.getTraitService().fetch(identifiers);
        }

        else if(CollectionUtils.isEmpty(identifiers)){
            dao = services.getTraitService().fetchByDialects(dialects);
        }else{
            dao = services.getTraitService().fetchByIdentifersAndDialects(identifiers,dialects);
        }

        Collection<TraitDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );
        var apiResult = ApiResult.<Collection<TraitDto>>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }



    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                   @RequestParam(defaultValue = "10") Integer size,
                                                                   @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                   @RequestHeader(required = false,name = "identifiers") Set<String> identifiers
                                                                   ) {

        size = size < 1? 50: size;

        Page<WordDao> results;
        if(!CollectionUtils.isEmpty(scripts)){
            List<UUID> ids = scripts.stream().map(UUID::fromString).toList();
             results = services.getWordService().fetchAll(page,size,ids);
        }else{
             results = services.getWordService().fetchAll(page,size);
        }

        List<WordDao> dao = results.getContent();

        List<WordDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

//        for (WordDto item : dto) {
//            String url = getWordUrl(item.getSku());
//            item.setUrl(url);
//
//            item.getTexts().forEach(text -> {
//                String textUrl = getWordTextUrl(item.getSku());
//                text.setUrl(textUrl);
//            });
//        }

        Page<WordDto> pages = new PageImpl<>(dto);
        PagedModel<WordDto> pagedModel = new PagedModel<>(pages);


        ApiResult<PagedModel<WordDto>> apiResult = ApiResult.<PagedModel<WordDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("text/{sku}")
    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(@PathVariable UUID sku) {
        TextDao dao = services.getTextService().fetch(sku).orElseThrow();
        TextDto dto = getObjectMapper().convertValue(dao, TextDto.class);
        //dto.setUrl(getWordTextUrl(dto.getSku()));
        //dto.getWord().setUrl(getWordUrl(dto.getWord().getSku()));

        var apiResult = ApiResult.<TextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("text")
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(@RequestParam(name = "identifiers") Collection<UUID> identifiers,
                                                                     @RequestParam(name = "scripts",required = false) Set<UUID> scripts
    ) {
        Collection<TextDao> dao;
        if(!CollectionUtils.isEmpty(scripts)){
            dao = services.getTextService().fetch(identifiers,scripts);
        }else {
           dao =  services.getTextService().fetch(identifiers);
        }

        Collection<TextDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );
        var apiResult = ApiResult.<Collection<TextDto>>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(@PathVariable UUID sku) {
        ContentDao dao = services.getContentService().fetch(sku).orElseThrow();
        ContentDto dto = getObjectMapper().convertValue(dao, ContentDto.class);
        //dto.setUrl(getWordContentUrl(dto.getSku()));

        var apiResult = ApiResult.<ContentDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }


    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(@RequestParam(value = "identifiers",required = false) Collection<UUID> identifiers,
                                                                           @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
                                                                           @RequestParam(name = "languages",required = false) Set<UUID> languages) {
        Collection<ContentDao> dao;
        if(CollectionUtils.isEmpty(identifiers) && CollectionUtils.isEmpty(scripts) && CollectionUtils.isEmpty(languages)){
            dao = services.getContentService().fetchAll();
        }
       else  if(CollectionUtils.isEmpty(scripts) && CollectionUtils.isEmpty(languages)){
            dao = services.getContentService().fetch(identifiers);
        }
        else if(CollectionUtils.isEmpty(languages)){
            dao = services.getContentService().fetchBySkuAndScripts(identifiers,scripts);
        }else if(CollectionUtils.isEmpty(scripts)){
            dao = services.getContentService().fetchBySkuAndLanguages(identifiers,languages);
        }else{
            dao = services.getContentService().fetchBySkuScriptsAndLanguages(identifiers, scripts,languages);
        }
        Collection<ContentDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );
        var apiResult = ApiResult.<Collection<ContentDto>>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(@PathVariable UUID sku) {
        PayloadDao dao = services.getPayloadService().fetch(sku).orElseThrow();
        PayloadDto dto = getObjectMapper().convertValue(dao, PayloadDto.class);

       // dto.setUrl(getWordPayloadUrl(dto.getSku()));

        var apiResult = ApiResult.<PayloadDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("payload")
    @Override
    public ResponseEntity<ApiResult<Collection<PayloadDto>>> fetchPayloads(
            @PathVariable(
                    name = "identifiers",
                    required = false
            )
            Collection<UUID> identifiers,

            @RequestHeader(
                    name = "scripts",
                    required = false
            )
            Set<UUID> scripts,

            @RequestHeader(
                    name = "languages",
                    required = false
            )
            Set<UUID> languages,

            @RequestHeader(
                    name = "dialects",
                    required = false
            )
            Set<UUID> dialects) {

        boolean hasIdentifiers = !CollectionUtils.isEmpty(identifiers);
        boolean hasScripts = !CollectionUtils.isEmpty(scripts);
        boolean hasLanguages = !CollectionUtils.isEmpty(languages);
        boolean hasDialects = !CollectionUtils.isEmpty(dialects);

        Collection<PayloadDao> dao;

        if (!hasIdentifiers && !hasScripts && !hasLanguages && !hasDialects) {

            // 1. Nothing
            dao = services.getPayloadService().fetchAll();

        } else if (hasIdentifiers && !hasScripts && !hasLanguages && !hasDialects) {

            // 2. I
            dao = services.getPayloadService().fetch(identifiers);

        } else if (!hasIdentifiers && hasScripts && !hasLanguages && !hasDialects) {

            // 3. S
            dao = services.getPayloadService().fetchAllByScripts(scripts);

        } else if (!hasIdentifiers && !hasScripts && hasLanguages && !hasDialects) {

            // 4. L
            dao = services.getPayloadService().fetchAllByLanguages(languages);

        } else if (!hasIdentifiers && !hasScripts && !hasLanguages && hasDialects) {

            // 5. D
            dao = services.getPayloadService().fetchAllByDialects(dialects);

        } else if (hasIdentifiers && hasScripts && !hasLanguages && !hasDialects) {

            // 6. I + S
            dao = services.getPayloadService().fetchAllByIdentifiersScriptsSkus(
                    identifiers,
                    scripts
            );

        } else if (hasIdentifiers && !hasScripts && hasLanguages && !hasDialects) {

            // 7. I + L
            dao = services.getPayloadService().fetchAllByIdentifiersAndLanguagesSkus(
                    identifiers,
                    languages
            );

        } else if (hasIdentifiers && !hasScripts && !hasLanguages && hasDialects) {

            // 8. I + D
            dao = services.getPayloadService().fetchAllByIdentifiersAndDialectsSkus(
                    identifiers,
                    dialects
            );

        } else if (!hasIdentifiers && hasScripts && hasLanguages && !hasDialects) {

            // 9. S + L
            dao = services.getPayloadService().fetchAllByScriptsAndLanguages(scripts, languages);

        } else if (!hasIdentifiers && hasScripts && !hasLanguages && hasDialects) {

            // 10. S + D
            dao = services.getPayloadService().fetchAllByScriptsAndDialects(scripts, dialects);

        } else if (!hasIdentifiers && !hasScripts && hasLanguages && hasDialects) {

            // 11. L + D
            dao = services.getPayloadService().fetchAllByLanguagesAndDialects(
                    languages,
                    dialects
            );

        } else if (hasIdentifiers && hasScripts && hasLanguages && !hasDialects) {

            // 12. I + S + L
            dao = services.getPayloadService().fetchAllByIdentifiersScriptsAndLanguages(
                    identifiers,
                    scripts,
                    languages
            );

        } else if (hasIdentifiers && hasScripts && !hasLanguages && hasDialects) {

            // 13. I + S + D
            dao = services.getPayloadService().fetchAllByIdentifiersScriptsAndDialects(
                    identifiers,
                    scripts,
                    dialects
            );

        } else if (hasIdentifiers && !hasScripts && hasLanguages && hasDialects) {

            // 14. I + L + D
            dao = services.getPayloadService().fetchAllByIdentifiersLanguagesAndDialects(
                    identifiers,
                    languages,
                    dialects
            );

        } else if (!hasIdentifiers && hasScripts && hasLanguages && hasDialects) {

            // 15. S + L + D
            dao = services.getPayloadService().fetchAllByScriptsLanguagesAndDialects(
                    scripts,
                    languages,
                    dialects
            );

        } else {

            // 16. I + S + L + D
            dao = services.getPayloadService()
                    .fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(
                            identifiers,
                            scripts,
                            languages,
                            dialects
                    );
        }

        Collection<PayloadDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );
        var apiResult = ApiResult.<Collection<PayloadDto>>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> update(DocumentRequest request) {
        return null;
    }
}