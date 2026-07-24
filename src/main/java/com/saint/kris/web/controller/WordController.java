package com.saint.kris.web.controller;

import com.saint.kris.annotation.ValidDocument;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExamplePayload;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.event.WordEvent;
import com.saint.kris.event.WordEventType;
import com.saint.kris.model.Types;
import com.saint.kris.service.*;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.KeyValuePair;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<WordDao>>> add(@RequestBody DocumentRequest request) {
        // get the script sheet

        Sheet words = getByName(request.getName(), request.getLanguage(), request.getVersion());
        Collection<Word> results = new ArrayList<>();
        ColumRequest columRequest = request.getColumns();
        Map<Character,Integer> converter = request.getConverter();
            for(Row word : words){
                if(!isRowEmpty(word)){
                    Integer row = getNumeric(word, columRequest.getWord().getRow(),converter);
                    Integer ordinal = getNumeric(word, columRequest.getWord().getOrdinal(),converter);
                    Integer script = getNumeric(word, columRequest.getScript().getOrdinal(),converter);
                    Integer language = getNumeric(word, columRequest.getLanguage().getOrdinal(),converter);
                    Integer dialect = getNumeric(word, columRequest.getDialect().getOrdinal(),converter);
                    Integer rank = getNumeric(word, columRequest.getWord().getRank(),converter);
                    Integer root = getOptionalNumeric(word,columRequest.getWord().getRoot(),converter);
                    String text = getText(word, columRequest.getWord().getText());

                    Word result = wordService.add(row, ordinal, script, language, dialect, rank, text,root);
                    results.add(result);
                }
            }

        Collection<WordDao> payloads = modelMapper.map(results, List.class);

        ApiResult<Collection<WordDao>> apiResult = ApiResult.<Collection<WordDao>>builder()
                .success(true)
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    public ResponseEntity<ApiResult<Page<WordDao>>> retrieveAll(
            @RequestParam(defaultValue = "0",name = "page") double page,
            @RequestParam(defaultValue = "10",name = "size") double size,
            @RequestParam(name = "maya",required = false) Types maya
    ) {
        Page<WordDao>  payloads;
        Integer intPage = (int) page;
        Integer intSize = (int) size;
       if(!ObjectUtils.isEmpty(maya)){
            payloads = wordService.fetchAllByMaya(maya,intPage,intSize);
       }else{
           payloads = wordService.fetchAll(intPage,intSize);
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
    public ResponseEntity<ApiResult<Collection<List<WordDao>>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Word> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getColumns().getWord().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getColumns().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getColumns().getImage().getRank());


                Word word =  wordService.add(ordinal,imageOrdinal,imageRank);
                results.add(word);
            }
        }

        Collection<List<WordDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<WordDao>>> apiResult = ApiResult.<Collection<List<WordDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
