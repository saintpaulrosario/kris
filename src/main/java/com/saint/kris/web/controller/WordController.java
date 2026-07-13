package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.event.WordEvent;
import com.saint.kris.event.WordEventType;
import com.saint.kris.model.Types;
import com.saint.kris.service.*;
import com.saint.kris.service.cache.WordCacheService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class WordController extends BaseLoader implements WordApi {
    private final ModelMapper modelMapper;
    private final WordService service;
    private final WordCacheService wordCacheService;
    private final ApplicationEventPublisher eventPublisher;

    @PostMapping
    public ResponseEntity<ApiResult<List<WordDao>>> add(@RequestBody @Valid DocumentRequest request,
                                                        @RequestParam(name = "type") Types type) {
        // get the script sheet

        Sheet words = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());
        ColumRequest sheetCols = request.getSheet().getColumns();
        Collection<Word> results = new ArrayList<>();

        if(Types.SCRIPT.equals(type) || Types.DIALECT.equals(type) || Types.LANGUAGE.equals(type)){
            results = add(type,request);
        }else{
            for(Row word : words){
                if(!isRowEmpty(word)){
                    Integer row = getNumeric(word, sheetCols.getWord().getRow());
                    Integer ordinal = getNumeric(word, sheetCols.getWord().getOrdinal());
                    Integer script = getNumeric(word, sheetCols.getScript().getOrdinal());
                    Integer language = getNumeric(word, sheetCols.getLanguage().getOrdinal());
                    Integer dialect = getNumeric(word, sheetCols.getDialect().getOrdinal());
                    Integer rank = getNumeric(word, sheetCols.getWord().getRank());
                    Integer root = getOptionalNumeric(word,sheetCols.getWord().getRoot());
                    String text = getText(word, sheetCols.getWord().getText());

                    Word result = service.add(row, ordinal, script, language, dialect, rank, text,root);
                    results.add(result);
                }
            }
        }

        List<WordDao> payloads = modelMapper.map(results, List.class);

        ApiResult<List<WordDao>> apiResult = ApiResult.<List<WordDao>>builder()
                .success(true)
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    private Collection<Word> add(Types type,DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        ColumRequest sheetCols = request.getSheet().getColumns();
        ColumRequest refCols = request.getRefSheet().getColumns();
        Collection<Word> results = new ArrayList<>();

        for(Row word : sheet){
            for(Row refRow : refSheet){
                if(!(isRowEmpty(refRow) && isRowEmpty(word))){
                    int refOrdinal = getNumeric(refRow, refCols.getWord().getOrdinal());
                    int ordinal = getNumeric(word, sheetCols.getWord().getOrdinal());

                    if(refCols.getWord().getReference().isOrdinal() && Objects.equals(ordinal, refOrdinal)){
                        int row = getNumeric(refRow, sheetCols.getWord().getRow());
                        int rank  = getNumeric(word, sheetCols.getWord().getRank());
                        int script  = getNumeric(word, sheetCols.getScript().getOrdinal());
                        int language  = getNumeric(word, sheetCols.getLanguage().getOrdinal());
                        int dialect  = getNumeric(word, sheetCols.getDialect().getOrdinal());
                        Integer root = getOptionalNumeric(word,sheetCols.getWord().getRoot());
                        String payload = getText(word,sheetCols.getWord().getText());
                        switch (type){
                            case SCRIPT -> {
                                Word result = service.add(row, ordinal,script,null,null,rank,payload,null);
                                results.add(result);
                            }
                            case LANGUAGE -> {
                                Word result = service.add(row, ordinal,script,language,null,rank,payload,null);
                                results.add(result);
                            }
                            default -> {
                                Word result = service.add(row, ordinal,script,language,dialect,rank,payload,null);
                                results.add(result);
                            }
                        }
                    }
                }
            }
        }
        return results;
    }



    @GetMapping
    public ResponseEntity<ApiResult<Page<WordDao>>> retrieveAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        //Collection<WordDao> payloads = payloads = wordCacheService.retrieveAll();
//
//        if(!ObjectUtils.isEmpty(payloads)){
//            payloads = wordService.retrieveAll();
//
//            WordEvent wordEvent = WordEvent.builder()
//                    .type(WordEventType.WORD_FETCHED)
//                    .payload(payloads)
//                    .build();
//            eventPublisher.publishEvent(wordEvent);
//        }

       Page<WordDao>  payloads = service.retrieveAll(page,size);

        ApiResult<Page<WordDao>> apiResult = ApiResult.<Page<WordDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<WordDao>> retrieveBySkuOrOrdinal(
            @PathVariable String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name = "ordinal",required = false) boolean ordinal) {
        WordDao payload;
        if((ordinal && sku) || (!ordinal && !sku)){
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        else if(!ObjectUtils.isEmpty(sku)){
            UUID skuUuid = UUID.fromString(identifier);
            payload = service.fetch(skuUuid).orElseThrow();
        }else {
            Integer ordinalInt = Integer.parseInt(identifier);
            payload = service.fetch(ordinalInt).orElseThrow();
        }

        WordEvent wordEvent = WordEvent.builder()
                .type(WordEventType.WORD_FETCHED)
                .payload(List.of(payload))
                .build();

        eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDao>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }

}
