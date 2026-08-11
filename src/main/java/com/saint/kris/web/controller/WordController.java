package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.PayloadService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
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

        Page<WordDao> wordDaos = service.getAllProjectedBy(pageable);
        List<WordDetailDao> results = new ArrayList<>();
        for (WordDao wordDao : wordDaos.getContent()) {
            IdentifierDto wordDto = getObjectMapper().convertValue(wordDao, IdentifierDto.class);
            Collection<IdentifierDao> imagesDao = wordDao.getImages();
            Collection<IdentifierDto> imagesDto = getObjectMapper().convertValue(imagesDao, new TypeReference<>() {
            });
            var detailDaoBuilder = WordDetailDao.builder().word(wordDto).images(imagesDto);

            Collection<WordDetailTextDao> texts = new ArrayList<>();
            Collection<TextDao> textDaos;
            if(CollectionUtils.isEmpty(scripts)){
                WordDetailTextDao.WordDetailTextDaoBuilder attributeDaoBuilder = WordDetailTextDao.builder();
                // todo find all scripts from text
                textDaos = textService.fetchAllByWord(wordDao.getSku());
                for(TextDao dao: textDaos){
                    IdentifierDao scriptDao = dao.getScript();
                    IdentifierDto scriptDto = getObjectMapper().convertValue(scriptDao, IdentifierDto.class);
                    attributeDaoBuilder.script(scriptDto);
                    Collection<ContentDao> contentDaos;
                    if(CollectionUtils.isEmpty(languages)){
                        contentDaos = contentService.fetchByText(dao.getSku());
                    }else{
                        contentDaos = contentService.fetchAllByTextAndLanguages(dao.getSku(),languages);
                    }
                    
                    for(ContentDao contentDao: contentDaos){
                        attributeDaoBuilder.language(contentDao.)
                    }



                    Collection<PayloadDao> payloadDaos;
//                    if(CollectionUtils.isEmpty(dialects)){
//                        payloadDaos = payloadService.findAllBy
//                    }
                     if(CollectionUtils.isEmpty(contentDaos)){
                        payloadDaos = payloadService.findAllByWord(wordDao.getSku());
                        Collection<UUID> values = new ArrayList<>();
                        for(var payloadItem: payloadDaos){
                           values.add(payloadItem.getSku());
                        }
                        attributeDaoBuilder.values(values);
                    }else{
                        for(var contentItem : contentDaos){
                            payloadDaos = payloadService.findAllByContent(contentItem.getSku());

                            for(var payloadItem : payloadDaos){
                                attributeDaoBuilder.text(payloadItem);
                            }
                        }
                    }

                }
                WordDetailTextDao wordDetailTextDao =  attributeDaoBuilder.build();
                texts.add(wordDetailTextDao);
                // find all languages from content
                // find all dialects from payload
            }else {
                textDaos = textService.fetchAllByWordAndScripts(wordDao.getSku(),scripts);
                for(TextDao textDao: textDaos){
                    Collection<ContentDao> contentDaos;
                    if(CollectionUtils.isEmpty(languages)){
                        // find all languages from content
                        // find all dialects from payload
                    }else{
                        contentDaos = contentService.fetchAllByTextAndLanguages(textDao.getSku(),languages);
                        for(ContentDao contentDao: contentDaos){
                            if(CollectionUtils.isEmpty(contentDao.getLanguages())){
                                // find all languages from content
                            }else{
                                for(IdentifierDao langId: contentDao.getLanguages()){
                                    attributeDaoBuilder.language(langId);
                                    Collection<PayloadDao> payloadDaos;
                                    if(CollectionUtils.isEmpty(dialects)){
                                        // find all dialect from payload
                                    }else{
                                        payloadDaos = payloadService
                                                .fetchAllByContentLanguageAndDialects(contentDao.getSku(),langId.getSku(),dialects);

                                        if(CollectionUtils.isEmpty(payloadDaos)){
                                            // find all dialects by content
                                            payloadDaos = payloadService
                                                    .fetchAllByContentLanguage(contentDao.getSku(),langId.getSku());
                                        }else{
                                            for(PayloadDao payloadDao: payloadDaos){
                                                attributeDaoBuilder.text(payloadDao).sounds(payloadDao.getSounds());
                                            }
                                        }

                                    }
                                }
                            }
                        }
                    }

                }
                WordDetailTextDao wordDetailTextDao =  attributeDaoBuilder.build();
                texts.add(wordDetailTextDao);
            }
           WordDetailDao wordDetailDao = detailDaoBuilder.texts(texts).build();
            results.add(wordDetailDao);
        }

        Page<WordDetailDao> pages = new PageImpl(results,pageable,results.size());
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