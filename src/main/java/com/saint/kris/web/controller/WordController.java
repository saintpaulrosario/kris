package com.saint.kris.web.controller;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.Types;
import com.saint.kris.service.*;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.lang.reflect.Type;
import java.util.*;

@RestController
@RequestMapping("word")
@Slf4j
@RequiredArgsConstructor
public class WordController extends BaseLoader implements WordApi<Word,WordDao> {
    private final ModelMapper modelMapper;
    private final WordFacade<Word,WordDao> wordService;
    private final MediumFacade<Image, ImageDao> imageService;
    private final ApplicationEventPublisher eventPublisher;
    private final NumericalConverter numericalConverter;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody DocumentRequest request) {
        // get the script sheet

        Sheet words = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<Word> results = new ArrayList<>();
        ColumRequest columRequest = request.getSheet();

        Map<String,Integer> converter = numericalConverter.convert(request.getConverter());
        NumberSystem system = request.getConverter() == null
                ? null: request.getConverter().getNumberSystem();
            for(Row word : words){
                if(!isRowEmpty(word)){
                    Integer row = getNumeric(word, columRequest.getWord().getRow(),converter,system);
                    Integer ordinal = getNumeric(word, columRequest.getWord().getOrdinal(),converter,system);
                    Integer script = getNumeric(word, columRequest.getScript().getOrdinal(),converter,system);
                    String text = getText(word, columRequest.getWord().getText());

                    Word result = wordService.add(row, ordinal, script,text);
                    results.add(result);
                }
            }

        Type targetType = new TypeToken<Collection<IdentifierResponse>>() {}.getType();

        Collection<IdentifierResponse> payloads = modelMapper.map(results, targetType);

        for (IdentifierResponse item : payloads) {
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/word/{sku}")
                    .buildAndExpand(item.getSku())
                    .toUriString();

            item.setUrl(url);
        }



        ApiResult<Collection<IdentifierResponse>> apiResult = ApiResult.<Collection<IdentifierResponse>>builder()
                .success(true)
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Page<WordDao>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(name = "maya",required = false) Types maya
    ) {
        Page<WordDao>  payloads;
       if(!ObjectUtils.isEmpty(maya)){
            payloads = wordService.fetchAllByMaya(maya,page,size);
       }else{
           payloads = wordService.fetchAll(page,size);
       }
        ApiResult<Page<WordDao>> apiResult = ApiResult.<Page<WordDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<WordDao>> fetch(
            @PathVariable UUID identifier
    ) {
        WordDao payload = wordService.fetch(identifier).orElseThrow();

//        WordEvent wordEvent = WordEvent.builder()
//                .type(WordEventType.WORD_FETCHED)
//                .payload(List.of(payload))
//                .build();

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    @PutMapping("image")
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Word> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getWord().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage().getOrdinal());

                Word word =  wordService.add(ordinal,imageOrdinal);
                results.add(word);
            }
        }

        Type targetType = new TypeToken<Collection<IdentifierResponse>>() {}.getType();

        Collection<IdentifierResponse> payload = modelMapper.map(results, targetType);

        for (IdentifierResponse item : payload) {
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/image/{sku}")
                    .buildAndExpand(item.getSku())
                    .toUriString();

            item.setUrl(url);
        }

        ApiResult<Collection<IdentifierResponse>> apiResult = ApiResult.<Collection<IdentifierResponse>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
