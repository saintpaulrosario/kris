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
import com.saint.kris.web.api.DefinitionApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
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
@RequestMapping("definition")
public class DefinitionController extends DefinitionApi {
    private final DefinitionService service;
    private final DefinitionTextService textService;
    private final DefinitionContentService contentService;
    private final DefinitionPayloadService payloadService;
    private final DefinitionTraitService traitService;
    private final ModelMapper modelMapper;


    private final WordControllerFacade<Definition, DefinitionDao,
            DefinitionText, DefinitionTextDao,
            DefinitionContent, DefinitionContentDao,
            DefinitionPayload,DefinitionPayloadDao,
            DefinitionTrait, DefinitionTraitDao> facade;

    public DefinitionController(NumericalConverter numericalConverter, ObjectMapper objectMapper,
                                DefinitionService service, DefinitionTextService textService,
                                DefinitionContentService contentService,
                                DefinitionPayloadService payloadService, DefinitionTraitService traitService,
                                ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.traitService = traitService;
        this.modelMapper = modelMapper;
        this.facade = new WordControllerFacade<>(service,textService,contentService,payloadService,traitService);
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody @Valid DocumentRequest request) {
       Collection<WordModel> models = getModels(request);
        Collection<Definition>  results = facade.add(models);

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
        DefinitionDao dao = service.fetch(identifier).orElseThrow();

        DefinitionDto dto = getObjectMapper().convertValue(
                dao,
                DefinitionDto.class
        );


        dto.setUrls(Set.of(getWordTextUrl(dto.getSku()), getDefinitionUrl(dto.getSku())));
        dto.getTexts().forEach(t-> t.setUrls(Set.of(getWordTextUrl(t.getSku()),getDefinitionTextUrl(t.getSku()))));

        ApiResult<DefinitionDto> apiResult = ApiResult.<DefinitionDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<DefinitionDto>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "100") Integer size,
            @RequestParam(required = false,name = "scripts") Set<String> scripts,
            @RequestParam(required = false,name = "identifiers") Set<String> identifiers,
            @RequestParam(required = false,name = "rows") Set<Integer> rows

    ) {

        Page<DefinitionDao> dao = facade.fetchAll(page,size,identifiers,scripts);

        List<DefinitionDto> dto = getObjectMapper().convertValue(
                dao.getContent(),
                new TypeReference<>() {
                }
        );

        for(DefinitionDto item: dto){
            item.setUrls(Set.of(getDefinitionUrl(item.getSku()),getWordUrl(item.getSku())));
            item.getTexts().forEach(x-> x.setUrls(Set.of(getDefinitionTextUrl(x.getSku()),getWordUrl(x.getSku()))));
        }

        Page<DefinitionDto> pages = new PageImpl<>(dto);
        PagedModel<DefinitionDto> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<DefinitionDto>> apiResult = ApiResult.<PagedModel<DefinitionDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }


    @GetMapping("text/{identifier}")
    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(@PathVariable("identifier") UUID sku) {
        TextDao dao = textService.fetch(sku).orElseThrow();

        TextDto dto = getObjectMapper().convertValue(
                dao,
                TextDto.class
        );

        dto.setUrls(Set.of(getDefinitionTextUrl(dto.getSku()),getWordTextUrl(dto.getSku())));
        dto.getWord().setUrls(Set.of(getWordUrl(dto.getWord().getSku())));
        dto.getScript().setUrls(Set.of(getWordTextUrl(dto.getScript().getSku()),getWordUrl(dto.getSku())));

        dto.getContents().forEach(x-> x.setUrls(Set.of(getDefinitionContentUrl(x.getSku()),getWordContentUrl(x.getSku()))));

        ApiResult<TextDto> apiResult = ApiResult.<TextDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchTextNyRow(Integer row) {
        return null;
    }

    @GetMapping("text")
    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
            @RequestParam(name = "scripts",required = false) Set<UUID> scripts) {

        Collection<DefinitionTextDao> dao;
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
        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TextDto>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts) {
        return null;
    }

    @GetMapping("content/{identifier}")
    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(@PathVariable(name = "identifier") UUID sku) {
        ContentDao dao = contentService.fetch(sku).orElseThrow();

        ContentDto dto = getObjectMapper().convertValue(
                dao,
                ContentDto.class
        );

        dto.setUrls(Set.of(getWordContentUrl(dto.getSku()),getDefinitionContentUrl(dto.getSku())));

        dto.getText().setUrls(Set.of(getWordContentUrl(dto.getText().getSku()),getDefinitionContentUrl(dto.getText().getSku())));

        dto.getLanguages().forEach(l-> l.setUrls(Set.of(getWordUrl(l.getSku()),getDefinitionContentUrl(l.getSku()))));

        dto.getPayloads().forEach(p-> p.setUrls(Set.of(getDefinitionPayloadUrl(p.getSku()),getWordPayloadUrl(p.getSku()))));


        ApiResult<ContentDto> apiResult = ApiResult.<ContentDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContentByRow(Integer row) {
        return null;
    }

    @PostMapping("content")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);
        Collection<DefinitionContent> results = facade.addContents(models);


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
    public ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
           @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
           @RequestParam(name = "languages",required = false) Set<UUID> languages) {


        Collection<DefinitionContentDao> dao;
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

    @GetMapping("payload/{identifier}")
    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(@PathVariable(name = "identifier") UUID sku) {
        PayloadDao dao = payloadService.fetch(sku).orElseThrow();

        PayloadDto dto = getObjectMapper().convertValue(
                dao,
                PayloadDto.class
        );

        dto.setUrls(Set.of(getDefinitionPayloadUrl(dto.getSku()),getWordPayloadUrl(dto.getSku())));

        dto.getContent().setUrls(Set.of(getDefinitionContentUrl(dto.getContent().getSku()),getWordContentUrl(dto.getContent().getSku())));



        dto.getDialects().forEach(d-> d.setUrls(Set.of(getWordUrl(d.getSku()),getDialectUrl(d.getSku()))));

        ApiResult<PayloadDto> apiResult = ApiResult.<PayloadDto>builder()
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
           @RequestParam(name = "identifiers",required = false) Collection<UUID> identifiers,
           @RequestParam(name = "scripts",required = false) Set<UUID> scripts,
           @RequestParam(name = "languages",required = false) Set<UUID> languages,
           @RequestParam(name = "dialects",required = false) Set<UUID> dialects) {
        boolean hasIdentifiers = !CollectionUtils.isEmpty(identifiers);
        boolean hasScripts = !CollectionUtils.isEmpty(scripts);
        boolean hasLanguages = !CollectionUtils.isEmpty(languages);
        boolean hasDialects = !CollectionUtils.isEmpty(dialects);

        Collection<DefinitionPayloadDao> dao;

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
        return ResponseEntity.ok(apiResult);
    }

    @PutMapping
    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionDto>>> update(@RequestBody DocumentRequest request) {
//        Collection<WordModel> models = getReferenceModels(request);
//        Collection<DefinitionContent> results = new ArrayList<>();
//        for(WordModel model: models){
//            WordMetadata reference = model.getReference();
//            WordMetadata word = model.getWord();
//            DefinitionContent content =  contentService.update(word.getOrdinal(),
//                    word.getText(),
//                    word.getScript(), reference.getLanguage(),reference.getDialect());
//            results.add(content);
//        }
//
//        Collection<DefinitionContent> responses = modelMapper.map(
//                results,
//                new TypeToken<Collection<DefinitionContent>>() {}.getType()
//        );
//
//        responses.forEach(dto ->{
//            dto.setUrls(Set.of(getTranslationUrl(dto.getSku()),getWordUrl(dto.getSku())));
//        });
//
//        var apiResult =  ApiResult.<Collection<DefinitionContent>>builder()
//                .success(true)
//                .payload(responses)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        return null;
    }

    @PostMapping("image")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(DocumentRequest request) {
        return null;
    }

    // todo fetch sound
    // todo ferch images

    @PostMapping("sound")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(DocumentRequest request) {
        return null;
    }


    @GetMapping("trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<DefinitionTraitDto>> fetchTrait(@PathVariable(name = "identifier") UUID sku) {
        DefinitionTraitDao dao = traitService.fetch(sku).orElseThrow();
        DefinitionTraitDto dto = getObjectMapper().convertValue(dao,DefinitionTraitDto.class);

        dto.setUrls(Set.of(getWordTraitUrl(dto.getSku()),getDefinitionTraitUrl(dto.getSku())));
        dto.getExamples().forEach(x-> x.setUrls(Set.of(getExampleUrl(x.getSku()),getWordUrl(x.getSku()))));

        ApiResult<DefinitionTraitDto> apiResult = ApiResult.<DefinitionTraitDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @Override
    public ResponseEntity<ApiResult<DefinitionTraitDto>> fetchTraitByRow(Integer row) {
        return null;
    }

    @GetMapping("trait")
    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionTraitDto>>> fetchTraits(@RequestParam(value = "identifier",required = false) List<UUID> identifiers,
                                                                                 @RequestParam(value = "dialects",required = false) List<UUID> dialects) {

        Collection<DefinitionTraitDao> dao;
        if(!CollectionUtils.isEmpty(dialects) && !CollectionUtils.isEmpty(identifiers)){
            dao = traitService.fetchByIdentifersAndDialects(identifiers,dialects);
        }
        else if(CollectionUtils.isEmpty(dialects) && CollectionUtils.isEmpty(identifiers)){
            dao = traitService.fetch();
        }
        else if(CollectionUtils.isEmpty(identifiers)){
            dao = traitService.fetchByDialects(dialects);
        }else{
            dao = traitService.fetch(identifiers);
        }

        List<DefinitionTraitDto> dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );

        dto.forEach(d->{
            d.setUrls(Set.of(getWordTraitUrl(d.getSku()),getDefinitionTraitUrl(d.getSku())));
            d.getExamples().forEach(e-> e.setUrls(Set.of(getWordUrl(e.getSku()),getExampleUrl(e.getSku()))));

        });

        ApiResult<Collection<DefinitionTraitDto>> apiResult = ApiResult.<Collection<DefinitionTraitDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionTraitDto>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects) {
        return null;
    }

//    @PostMapping("example")
//    @Override
//    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> example(@RequestBody DocumentRequest request) {
//        Collection<WordModel> models = getReferenceModels(request);
//
//
//            Collection<Definition> results = new ArrayList<>();
//            for(WordModel model: models){
//                WordMetadata word = model.getWord();
//                WordMetadata reference = model.getReference();
//                Definition result = service.example(word.getOrdinal(), reference.getOrdinal());
//                results.add(result);
//            }
////
////        List<IdentifierDto> dto = getObjectMapper().convertValue(
////                results,
////                new TypeReference<>() {
////                }
////        );
//
//
//        Collection<IdentifierDto> dto = modelMapper.map(
//                results,
//                new TypeToken<Collection<IdentifierDto>>() {}.getType()
//        );
//
//
//        dto.forEach(x->{
//            x.setUrls(Set.of(getWordTraitUrl(x.getSku()),getDefinitionTraitUrl(x.getSku())));
//
//        });
//
//        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
//                .payload(dto)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }

    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionDto>>> example() {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DefinitionDto>>> example(UUID identifier) {
        return null;
    }


    @GetMapping("translation/trait/{identifier}")
    @Override
    public ResponseEntity<ApiResult<DefinitionDto>> fetchByTranslationTrait(@PathVariable(name = "identifier") UUID identifier) {
       DefinitionDao dao = service.fetchByTranslationTrait(identifier);


        DefinitionDto dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );


        ApiResult<DefinitionDto> apiResult = ApiResult.<DefinitionDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @PostMapping("translation")
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> translation(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getReferenceModels(request);


        Collection<Definition> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            WordMetadata reference = model.getReference();
            Definition result = service.translation(word.getOrdinal(),reference.getOrdinal());
            results.add(result);
        }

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


    @GetMapping("trait/{identifier}/definition")
    public ResponseEntity<ApiResult<DefinitionDto>> fetchByTrait(@PathVariable(name = "identifier") UUID identifier) {
        DefinitionDao dao = service.fetchByTrait(identifier).orElse(null);


        DefinitionDto dto = getObjectMapper().convertValue(
                dao,
                new TypeReference<>() {
                }
        );


        ApiResult<DefinitionDto> apiResult = ApiResult.<DefinitionDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
