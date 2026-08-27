package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.service.*;
import com.saint.kris.service.facade.WordServiceFacade;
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

@RestController
@RequestMapping("word")
public class WordController extends WordApi<WordDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    private final WordService wordService;
    private final TextService textService;
    private final ContentService contentService;
    private final PayloadService payloadService;
    private final TraitService traitService;
    private final ModelMapper modelMapper;

    private final WordControllerFacade<Word,WordDao, Text, TextDao, Content, ContentDao, Payload,PayloadDao, Trait,TraitDao> facade;

    public WordController(NumericalConverter numericalConverter, ObjectMapper objectMapper, WordService wordService, TextService textService, ContentService contentService, PayloadService payloadService, TraitService traitService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.wordService = wordService;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.traitService = traitService;
        this.modelMapper = modelMapper;
        this.facade = new WordControllerFacade<>(wordService,textService,contentService,payloadService ,traitService);
    }


    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<WordDto>> fetch(@PathVariable UUID sku) {
        WordDao dao = wordService.fetch(sku).orElseThrow();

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
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }

    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<TraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        TraitDao dao = traitService.fetch(sku).orElseThrow();
        TraitDto dto = getObjectMapper().convertValue(dao,TraitDto.class);

        var apiResult = ApiResult.<TraitDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<TraitDto>>> fetchTraits(@RequestParam(name = "identifiers",required = false) List<UUID> identifiers,
                                                                       @RequestParam(name = "dialects",required = false)  List<UUID> dialects) {

        Collection<TraitDao> dao;
        if(CollectionUtils.isEmpty(dialects) && CollectionUtils.isEmpty(identifiers)){
            dao = traitService.fetch();
        }
       else  if(CollectionUtils.isEmpty(dialects)){
           dao = traitService.fetch(identifiers);
        }

        else if(CollectionUtils.isEmpty(identifiers)){
            dao = traitService.fetchByDialects(dialects);
        }else{
            dao = traitService.fetchByIdentifersAndDialects(identifiers,dialects);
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

    @Override
    public ResponseEntity<ApiResult<Collection<TraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDto>>> fetchAll(@RequestParam(defaultValue = "0") Integer page,
                                                                   @RequestParam(defaultValue = "10") Integer size,
                                                                   @RequestHeader(required = false,name = "scripts") Set<String> scripts,
                                                                   @RequestHeader(required = false,name = "identifiers") Set<String> identifiers,
                                                                   @RequestParam(required = false,name = "rows") Set<Integer> rows
                                                                   ) {

        size = size < 1? 50: size;

        Page<WordDao> results = facade.fetchAll(page,size,identifiers,scripts);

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
        TextDao dao = textService.fetch(sku).orElseThrow();
        TextDto dto = getObjectMapper().convertValue(dao, TextDto.class);
        //dto.setUrl(getWordTextUrl(dto.getSku()));
        //dto.getWord().setUrl(getWordUrl(dto.getWord().getSku()));

        var apiResult = ApiResult.<TextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchTextNyRow(Integer row) {
        return null;
    }


    @GetMapping("text")
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(@RequestParam(name = "identifiers") Collection<UUID> identifiers,
                                                                     @RequestParam(name = "scripts",required = false) Set<UUID> scripts
    ) {
        Collection<TextDao> dao;
        if(!CollectionUtils.isEmpty(scripts)){
            dao = textService.fetch(identifiers,scripts);
        }else {
           dao =  textService.fetch(identifiers);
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

    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{sku}")
    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(@PathVariable UUID sku) {
        ContentDao dao = contentService.fetch(sku).orElseThrow();
        ContentDto dto = getObjectMapper().convertValue(dao, ContentDto.class);
        //dto.setUrl(getWordContentUrl(dto.getSku()));

        var apiResult = ApiResult.<ContentDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request) {
        return null;
    }


    @GetMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(
            @RequestParam(value = "identifiers",required = false) Collection<UUID> identifiers,
                                                                           @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
                                                                           @RequestParam(name = "languages",required = false) Set<UUID> languages
    ) {
        Collection<ContentDao> dao;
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

    @Override
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContentsByRow(Collection<Integer> rows, Set<UUID> Script, Set<UUID> languages) {
        return null;
    }

    @GetMapping("payload/{sku}")
    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(@PathVariable UUID sku) {
        PayloadDao dao = payloadService.fetch(sku).orElseThrow();
        PayloadDto dto = getObjectMapper().convertValue(dao, PayloadDto.class);

       // dto.setUrl(getWordPayloadUrl(dto.getSku()));

        var apiResult = ApiResult.<PayloadDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayloadByRow(Integer row) {
        return null;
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
            dao = payloadService.fetchAll();

        } else if (hasIdentifiers && !hasScripts && !hasLanguages && !hasDialects) {

            // 2. I
            dao = payloadService.fetch(identifiers);

        } else if (!hasIdentifiers && hasScripts && !hasLanguages && !hasDialects) {

            // 3. S
            dao = payloadService.fetchAllByScripts(scripts);

        } else if (!hasIdentifiers && !hasScripts && hasLanguages && !hasDialects) {

            // 4. L
            dao = payloadService.fetchAllByLanguages(languages);

        } else if (!hasIdentifiers && !hasScripts && !hasLanguages && hasDialects) {

            // 5. D
            dao = payloadService.fetchAllByDialects(dialects);

        } else if (hasIdentifiers && hasScripts && !hasLanguages && !hasDialects) {

            // 6. I + S
            dao = payloadService.fetchAllByIdentifiersScriptsSkus(
                    identifiers,
                    scripts
            );

        } else if (hasIdentifiers && !hasScripts && hasLanguages && !hasDialects) {

            // 7. I + L
            dao = payloadService.fetchAllByIdentifiersAndLanguagesSkus(
                    identifiers,
                    languages
            );

        } else if (hasIdentifiers && !hasScripts && !hasLanguages && hasDialects) {

            // 8. I + D
            dao = payloadService.fetchAllByIdentifiersAndDialectsSkus(
                    identifiers,
                    dialects
            );

        } else if (!hasIdentifiers && hasScripts && hasLanguages && !hasDialects) {

            // 9. S + L
            dao = payloadService.fetchAllByScriptsAndLanguages(scripts, languages);

        } else if (!hasIdentifiers && hasScripts && !hasLanguages && hasDialects) {

            // 10. S + D
            dao = payloadService.fetchAllByScriptsAndDialects(scripts, dialects);

        } else if (!hasIdentifiers && !hasScripts && hasLanguages && hasDialects) {

            // 11. L + D
            dao = payloadService.fetchAllByLanguagesAndDialects(
                    languages,
                    dialects
            );

        } else if (hasIdentifiers && hasScripts && hasLanguages && !hasDialects) {

            // 12. I + S + L
            dao = payloadService.fetchAllByIdentifiersScriptsAndLanguages(
                    identifiers,
                    scripts,
                    languages
            );

        } else if (hasIdentifiers && hasScripts && !hasLanguages && hasDialects) {

            // 13. I + S + D
            dao = payloadService.fetchAllByIdentifiersScriptsAndDialects(
                    identifiers,
                    scripts,
                    dialects
            );

        } else if (hasIdentifiers && !hasScripts && hasLanguages && hasDialects) {

            // 14. I + L + D
            dao = payloadService.fetchAllByIdentifiersLanguagesAndDialects(
                    identifiers,
                    languages,
                    dialects
            );

        } else if (!hasIdentifiers && hasScripts && hasLanguages && hasDialects) {

            // 15. S + L + D
            dao = payloadService.fetchAllByScriptsLanguagesAndDialects(
                    scripts,
                    languages,
                    dialects
            );

        } else {

            // 16. I + S + L + D
            dao = payloadService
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