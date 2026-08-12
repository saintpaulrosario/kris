package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.*;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("word")
public class WordController extends WordApi<WordDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    private final WordService service;
    private final TextService textService;
    private final ContentService contentService;
    private final PayloadService payloadService;
    private final TranslationService translationService;
    private final ModelMapper modelMapper;

    public WordController(NumericalConverter numericalConverter, ObjectMapper objectMapper, WordService service, TextService textService, ContentService contentService, PayloadService payloadService, TranslationService translationService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.translationService = translationService;
        this.modelMapper = modelMapper;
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
        //dto.setUrl(getWordTextUrl(dto.getSku()));
        //dto.getWord().setUrl(getWordUrl(dto.getWord().getSku()));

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
        //dto.setUrl(getWordContentUrl(dto.getSku()));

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

       // dto.setUrl(getWordPayloadUrl(dto.getSku()));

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
    public ResponseEntity<ApiResult<PagedModel<WordDetailDao>>> fetchDetails(
            @RequestParam(defaultValue = "0", name = "page") Integer page,
            @RequestParam(defaultValue = "100", name = "size") Integer size,
            @RequestHeader(name = "scripts", required = false) List<UUID> scripts,
            @RequestHeader(name = "languages", required = false) List<UUID> languages,
            @RequestHeader(name = "dialects", required = false) List<UUID> dialects
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<Word> words = service.getAllProjectedBy(pageable);
        List<WordDetailDao> results = new ArrayList<>();
        for (Word word : words.getContent()) {
            IdentifierDto wordDto = modelMapper.map(word, IdentifierDto.class);
            Collection<Image> images = word.getImages();
            Collection<IdentifierDto> imagesDto = getObjectMapper().convertValue(images, new TypeReference<>() {
            });

            var detailDaoBuilder = WordDetailDao.builder().word(wordDto).images(imagesDto);

            for(Text text: word.getTexts()){
                Collection<WordDetailTextDao> texts = new ArrayList<>();

                var wordTextBuilder = WordDetailTextDao.builder();
                if(CollectionUtils.isEmpty(scripts)){
                    Script script = text.getScript();
                    IdentifierDto scriptDto = modelMapper.map(script, IdentifierDto.class);
                    wordTextBuilder.script(scriptDto);

                    Collection<WordTextDetailValue> values = new ArrayList<>();
                    for(Content content: text.getContents()){
                        var wordValueBuilder = WordTextDetailValue.builder();
                        if(CollectionUtils.isEmpty(content.getLanguages())){
                            for(Payload payload: content.getPayloads()){
                                IdentifierDto payloadDto = modelMapper.map(payload, IdentifierDto.class);
                                wordValueBuilder.text(payloadDto);
                                Collection<IdentifierDto> dialectsDto = modelMapper.map(payload.getDialects(), new TypeToken<Collection<IdentifierDto>>() {}.getType());
                                wordValueBuilder.dialects(dialectsDto);
                            }
                        }else{
                            for(Language language: content.getLanguages()){
                                IdentifierDto languageDto = modelMapper.map(language, LanguageDto.class);
                                wordValueBuilder.language(languageDto);
                                for(Payload payload: content.getPayloads()){
                                    IdentifierDto payloadDto = modelMapper.map(payload, IdentifierDto.class);
                                    wordValueBuilder.text(payloadDto);
                                    Collection<IdentifierDto> dialectsDto = modelMapper.map(payload.getDialects(), new TypeToken<Collection<IdentifierDto>>() {}.getType());
                                    wordValueBuilder.dialects(dialectsDto);
                                }

                            }
                        }
                        values.add(wordValueBuilder.build());
                    }
                    wordTextBuilder.values(values);


                }else {
                    if(scripts.contains(text.getScript().getSku())){
                        Script script = text.getScript();
                        IdentifierDto scriptDto = getObjectMapper().convertValue(script, IdentifierDto.class);
                        wordTextBuilder.script(scriptDto);
                        Collection<WordTextDetailValue> values = new ArrayList<>();
                        for(Content content : text.getContents()){
                            var wordValueBuilder = WordTextDetailValue.builder();
                            if(CollectionUtils.isEmpty(languages)){
                                for(Language language : content.getLanguages()){
                                    IdentifierDto languageDto = getObjectMapper().convertValue(language, LanguageDto.class);
                                    wordValueBuilder.language(languageDto);

                                    for(Payload payload :  content.getPayloads()){
                                        IdentifierDto payloadDto = getObjectMapper().convertValue(payload, IdentifierDto.class);
                                        wordValueBuilder.text(payloadDto);
                                        Collection<IdentifierDto> dialectsDto = getObjectMapper().convertValue(payload.getDialects(), new TypeReference<>() {
                                        });
                                        wordValueBuilder.dialects(dialectsDto);
                                    }
                                }
                            }else{
                                for(Language language: content.getLanguages()){
                                    if(languages.contains(language.getSku())){
                                        IdentifierDto languageDto = getObjectMapper().convertValue(language, LanguageDto.class);
                                        wordValueBuilder.language(languageDto);
                                    }
                                }
                            }
                            values.add(wordValueBuilder.build());
                        }
                        wordTextBuilder.values(values);
                    }
                }
                texts.add(wordTextBuilder.build());
                detailDaoBuilder.texts(texts);
            }
            results.add(detailDaoBuilder.build());
        }

        Page<WordDetailDao> pages = new PageImpl<>(results, pageable, results.size());
        PagedModel<WordDetailDao> pagedModel = new PagedModel<>(pages);

        ApiResult<PagedModel<WordDetailDao>> apiResult = ApiResult.<PagedModel<WordDetailDao>>builder()
                .payload(pagedModel)
                .build();
        return ResponseEntity.ok(apiResult);
    }

    // to do set scrips
    private WordDetailTextDao.WordDetailTextDaoBuilder getScripts(WordDao word,List<UUID> scripts,WordDetailTextDao.WordDetailTextDaoBuilder builder){
        return null;
    }
    // todo set languages
    private WordDetailTextDao.WordDetailTextDaoBuilder getLanguages(TextDao text,List<UUID> scripts, List<UUID> languages,
                                                                    WordDetailTextDao.WordDetailTextDaoBuilder builder){
        return null;
    }

    // TODO set payload values
    private WordDetailTextDao.WordDetailTextDaoBuilder getDialects(TextDao text,List<UUID> scripts, List<UUID> languages,
                                                                    List<UUID> dialects,
                                                                    WordDetailTextDao.WordDetailTextDaoBuilder builder){
        return null;
    }
}