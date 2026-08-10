package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Translation;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("translation")
@Slf4j
public class TranslationController extends WordApi<TranslationDto, TranslationTextDto, TranslationContentDto, TranslationPayloadDto, TranslationPayloadDto> {
    private final TranslationService translationService;
    private final TranslationPayloadService payloadService;
    private final TranslationTextService textService;
    private final TranslationContentService contentService;
    private final MediumFacade<Image, ImageDao> imageService;
    private final ModelMapper modelMapper;

    public TranslationController(NumericalConverter numericalConverter, ObjectMapper objectMapper, TranslationService translationService, TranslationPayloadService payloadService, TranslationTextService textService, TranslationContentService contentService, MediumFacade<Image, ImageDao> imageService, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.translationService = translationService;
        this.payloadService = payloadService;
        this.textService = textService;
        this.contentService = contentService;
        this.imageService = imageService;
        this.modelMapper = modelMapper;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Translation> results = new ArrayList<>();
        for(WordModel model: models){
           Translation word =  translationService.add(model.getOrdinal(), model.getScript(), model.getText());
           results.add(word);
        }

//
//        List<IdentifierDto> responses = getObjectMapper().convertValue(
//                results,
//                new TypeReference<List<IdentifierDto>>() {
//                }
//        );

        Collection<IdentifierDto> responses = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        responses.forEach(dto ->{
            dto.setUrl(getTranslationUrl(dto.getSku()));
        });

        var apiResult =  ApiResult.<Collection<IdentifierDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationDto>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "100") Integer size
    ) {
        Page<TranslationDao>  results = translationService.fetchAll(page,size);
        List<TranslationDao> daos = results.getContent();

        List<TranslationDto> dtos = getObjectMapper().convertValue(
                daos,
                new TypeReference<>() {
                }
        );

        for(TranslationDto dto: dtos){
           String url =  getTranslationUrl(dto.getSku());
            dto.setUrl(url);

            dto.getTexts().forEach(text->{
                String textUrl = getTranslationTextUrl(text.getSku());
                text.setUrl(textUrl);
            });
        }

        Page<TranslationDto> pages = new PageImpl<>(dtos);
        PagedModel<TranslationDto> pagedModel = new PagedModel<>(pages);



        ApiResult<PagedModel<TranslationDto>> apiResult = ApiResult.<PagedModel<TranslationDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationTextDto>>> fetchAllTexts(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationContentDto>>> fetchAllContents(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<TranslationContentDto>>> fetchAllPayloads(Integer page, Integer size) {
        return null;
    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<TranslationDto>> fetch(
            @PathVariable UUID sku
    ) {
        TranslationDao dao = translationService.fetch(sku).orElseThrow();

        TranslationDto dto = getObjectMapper().convertValue(dao, TranslationDto.class);

        String uri = getTranslationUrl(dto.getSku());
        dto.setUrl(uri);

        dto.getTexts().forEach(text -> {
            text.setUrl(getTranslationTextUrl(text.getSku()));
        });

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<TranslationDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

//    @GetMapping("/detail")
//    public ResponseEntity<ApiResult<DetailDto>> fetchAllDetails(
//            @RequestParam(defaultValue = "0",name = "page") Integer page,
//            @RequestParam(defaultValue = "100") Integer size,
//            @RequestParam(defaultValue = "scrips") List<UUID> scripts,
//            @RequestParam(name = "languages") List<UUID> languages,
//            @RequestParam(name = "dialects") List<UUID> dialects
//
//    ) {
//        List<TranslationDto> dao = translationService.fetchAll(page,size,scripts,languages,dialects);
//
//        TranslationDto dto = getObjectMapper().convertValue(dao, TranslationDto.class);
//
//        String uri = getTranslationUrl(dto.getSku());
//        dto.setUrl(uri);
//
//        dto.getTexts().forEach(text -> {
//            text.setUrl(getTranslationTextUrl(text.getSku()));
//        });
//
//        //eventPublisher.publishEvent(wordEvent);
//        var apiResult = ApiResult.<TranslationDto>builder()
//                .payload(dto)
//                .build();
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }

    @GetMapping("/text/{sku}")
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku){
        TranslationTextDao dao = textService.fetch(sku).orElseThrow();


        TranslationTextDto dto = getObjectMapper().convertValue(dao, TranslationTextDto.class);
        dto.setUrl(getTranslationTextUrl(dto.getSku()));

        dto.getWord().setUrl(getTranslationUrl(dto.getWord().getSku()));

        dto.getContents().forEach(content->{
            content.setUrl(getTranslationContentUrl(content.getSku()));
        });

        var apiResult = ApiResult.<TranslationTextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("/content/{sku}")
    public ResponseEntity<ApiResult<TranslationContentDto>> fetchContent(@PathVariable UUID sku) {

        TranslationContentDao dao = contentService.fetch(sku).orElseThrow();
        TranslationContentDto dto = getObjectMapper().convertValue(dao, TranslationContentDto.class);
        dto.setUrl(getTranslationContentUrl(dto.getSku()));
        dto.getPayloads().forEach(payload -> payload.setUrl(getTranslationPayloadUrl(payload.getSku())));

        ApiResult<TranslationContentDto> apiResult = ApiResult.<TranslationContentDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("/payload/{sku}")
    public ResponseEntity<ApiResult<TranslationPayloadDto>> fetchPayload(@PathVariable UUID sku) {

        TranslationPayloadDao dao = payloadService.fetch(sku).orElseThrow();
        TranslationPayloadDto dto = getObjectMapper().convertValue(dao, TranslationPayloadDto.class);

        dto.setUrl(getTranslationPayloadUrl(dto.getSku()));
        dto.getContent().setUrl(getTranslationContentUrl(dto.getContent().getSku()));
        dto.getTraits().forEach(trait -> getTranslationTraitUrl(trait.getSku()));

        ApiResult<TranslationPayloadDto> apiResult = ApiResult.<TranslationPayloadDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<TranslationDto>>> update(DocumentRequest request) {
        return null;
    }

    @Override
    @PostMapping("image")
    public ResponseEntity<ApiResult<Collection<TranslationDto>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Translation> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getWord().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage().getOrdinal());

                Translation word =  translationService.addImage(ordinal,imageOrdinal);
                results.add(word);
            }
        }

        Collection<TranslationDto> dto = getObjectMapper().convertValue(
                results,
                new TypeReference<>() {
                }
        );


        ApiResult<Collection<TranslationDto>> apiResult = ApiResult.<Collection<TranslationDto>>builder()
                .payload(dto)
                .build();



        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @Override
    @PostMapping("payload/sound")
    public ResponseEntity<ApiResult<Collection<TranslationPayloadDto>>> addSound(DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<TranslationPayload> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getWord().getOrdinal());
                Integer sound = getNumeric(row,request.getSheet().getImage().getOrdinal());
                Integer dialect = 0;

                TranslationPayload dao =  payloadService.addSound(ordinal,dialect,sound);
                results.add(dao);
            }
        }

        Collection<TranslationPayloadDto> dto = getObjectMapper().convertValue(
                results,
                new TypeReference<>() {
                }
        );


        ApiResult<Collection<TranslationPayloadDto>> apiResult = ApiResult.<Collection<TranslationPayloadDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
