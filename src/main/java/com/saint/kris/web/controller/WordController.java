package com.saint.kris.web.controller;

import com.saint.kris.annotation.ValidDocument;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExamplePayload;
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
    private final ApplicationEventPublisher eventPublisher;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<WordDao>>> add(@RequestBody @ValidDocument DocumentRequest request,
                                                              @RequestParam(name = "type",required = false) Types type) {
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

                    Word result = wordService.add(row, ordinal, script, language, dialect, rank, text,root,Types.WORD);
                    results.add(result);
                }
            }
        }

        Collection<WordDao> payloads = modelMapper.map(results, List.class);

        ApiResult<Collection<WordDao>> apiResult = ApiResult.<Collection<WordDao>>builder()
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
                if(!(isRowEmpty(refRow)|| isRowEmpty(word))){
                    Integer refOrdinal = getNumeric(refRow, refCols.getWord().getOrdinal());
                    Integer ordinal = getNumeric(word, sheetCols.getWord().getOrdinal());

                    if(refCols.getWord().getReference().getOrdinal() && Objects.equals(ordinal, refOrdinal)){
                        Integer row = getNumeric(word, sheetCols.getWord().getRow());
                        Integer rank  = getNumeric(word, sheetCols.getWord().getRank());
                        Integer script  = getNumeric(word, sheetCols.getScript().getOrdinal());
                        Integer language  = getNumeric(word, sheetCols.getLanguage().getOrdinal());
                        Integer dialect  = getNumeric(word, sheetCols.getDialect().getOrdinal());
                        Integer root = getOptionalNumeric(word,sheetCols.getWord().getRoot());
                        String payload = getText(word,sheetCols.getWord().getText());

                        Word result = wordService.add(row, ordinal,script,language,dialect,rank,payload,root,type);
                        results.add(result);
                    }
                }
            }
        }
        return results;
    }



    @GetMapping
    public ResponseEntity<ApiResult<Page<WordDao>>> retrieveAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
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
    public ResponseEntity<ApiResult<WordDao>> retrieveBySkuOrOrdinal(
            @PathVariable String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name = "ordinal",required = false) boolean ordinal
    ) {
        WordDao payload;
        if((ordinal && sku) || (!ordinal && !sku)){
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        else if(!ObjectUtils.isEmpty(sku)){
            UUID skuUuid = UUID.fromString(identifier);
            payload = wordService.fetch(skuUuid).orElseThrow();
        }else {
            Integer ordinalInt = Integer.parseInt(identifier);
            payload = wordService.fetch(ordinalInt).orElseThrow();
        }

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

}
