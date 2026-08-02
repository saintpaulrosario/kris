package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Translation;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("translation")
@Slf4j
public class TranslationController extends WordApi<TranslationDto, TranslationTextDto, WordContentDto,WordPayloadDto,WordPayloadDto> {
    private final TranslationService translationService;
    private final TranslationPayloadService translationPayloadService;
    private final TranslationTextService translationTextService;
    private final TranslationContentService translationContentService;
    private final MediumFacade<Image, ImageDao> imageService;

    public TranslationController(NumericalConverter numericalConverter, ObjectMapper objectMapper, TranslationService translationService, TranslationPayloadService translationPayloadService, TranslationTextService translationTextService, TranslationContentService translationContentService, MediumFacade<Image, ImageDao> imageService) {
        super(numericalConverter, objectMapper);
        this.translationService = translationService;
        this.translationPayloadService = translationPayloadService;
        this.translationTextService = translationTextService;
        this.translationContentService = translationContentService;
        this.imageService = imageService;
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


        List<IdentifierDto> responses = getObjectMapper().convertValue(
                results,
                new TypeReference<>() {
                }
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
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(name = "maya",required = false) Types maya
    ) {
        PagedModel<TranslationDao>  results = translationService.fetchAll(page,size);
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

    @GetMapping("/text/{sku}")
    public ResponseEntity<ApiResult<TranslationTextDto>> fetchText(@PathVariable UUID sku){
        TranslationTextDao dao = translationTextService.fetch(sku).orElseThrow();


        TranslationTextDto dto = getObjectMapper().convertValue(dao, TranslationTextDto.class);
        dto.setUrl(getTranslationTextUrl(dto.getSku()));

        String wordUrl = getTranslationUrl(dto.getTranslation().getSku());
        dto.getTranslation().setUrl(wordUrl);

        dto.getContents().forEach(content->{
            content.setUrl(getTranslationContentUrl(content.getSku()));
        });

        var apiResult = ApiResult.<TranslationTextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("/content/{sku}")
    public ResponseEntity<ApiResult<WordContentDto>> fetchContent(@PathVariable UUID sku) {

        TranslationContentDao dao = translationContentService.fetch(sku).orElseThrow();
        WordContentDto dto = getObjectMapper().convertValue(dao, WordContentDto.class);
        dto.setUrl(getTranslationContentUrl(dto.getSku()));
        dto.getPayloads().forEach(payload -> payload.setUrl(getTranslationPayloadUrl(payload.getSku())));

        ApiResult<WordContentDto> apiResult = ApiResult.<WordContentDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("/payload/{sku}")
    public ResponseEntity<ApiResult<WordPayloadDto>> fetchPayload(@PathVariable UUID sku) {

        TranslationPayloadDao dao = translationPayloadService.fetch(sku).orElseThrow();
        WordPayloadDto dto = getObjectMapper().convertValue(dao, WordPayloadDto.class);

        dto.setUrl(getTranslationPayloadUrl(dto.getSku()));
        dto.getContents().forEach(content-> getTranslationContentUrl(content.getSku()));
        dto.getTraits().forEach(trait -> getTranslationTraitUrl(trait.getSku()));

        ApiResult<WordPayloadDto> apiResult = ApiResult.<WordPayloadDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    @PutMapping("image")
    public ResponseEntity<ApiResult<Collection<TranslationDto>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Translation> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getWord().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getSheet().getImage().getRank());

                //Word word =  wordService.add(ordinal,imageOrdinal,imageRank);
                results.add(null);
            }
        }

        //WordPayloadDto dto = getObjectMapper().convertValue(dao, WordPayloadDto.class);
        //Collection<List<TranslationDto>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<TranslationDto>>> apiResult = ApiResult.<Collection<List<TranslationDto>>>builder()
                .payload(null)
                .build();

        return null;

        //return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
