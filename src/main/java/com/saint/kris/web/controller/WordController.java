package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.event.WordEvent;
import com.saint.kris.event.WordEventType;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.*;
import com.saint.kris.service.cache.WordCacheService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.tika.Tika;
import org.modelmapper.ModelMapper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.security.MessageDigest;
import java.util.*;

@RestController
@RequestMapping("word")
@RequiredArgsConstructor
public class WordController extends BaseLoader implements WordApi {
    private final ModelMapper modelMapper;
    private final WordService wordService;
    private final WordCacheService wordCacheService;
    private final ApplicationEventPublisher eventPublisher;

    @PostMapping
    public ResponseEntity<ApiResult<List<WordDao>>> add(@RequestBody @Valid WordRequest request) {
        // get the script sheet

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());

        List<Word> results = new ArrayList<>();

        for(Row row : words){
            if(!isRowEmpty(row)){
                int rowNum = getNumeric(row, request.getRow());
                int ordinal = getNumeric(row, request.getOrdinal());
                int script = getNumeric(row, request.getScript());
                int language = getNumeric(row, request.getLang());
                int dialect = getNumeric(row, request.getDialect());
                List<Integer> elements = getNumericList(row, request.getType());
                int root = getNumeric(row, request.getRoot());
                int rank = getNumeric(row, request.getRank());
                String text = getText(row, request.getPayload());
                List<Integer> soundOrdinals = getNumericList(row, request.getSound());
                List<Integer> imageOrdinals = getNumericList(row, request.getImage());

                List<MediaRequest> sounds = new ArrayList<>();
                List<MediaRequest> images = new ArrayList<>();
                rank = rank == -1 ? 1 : rank;

                for(Integer item: soundOrdinals){
                    File file = getFile(item,"sound").orElseThrow();
                    MediaRequest media = getMediaRequest(file);
                    media.setOrdinal(item);
                    sounds.add(media);
                }

                for(Integer item: imageOrdinals){
                    File file = getFile(item,"image").orElseThrow();
                    MediaRequest media = getMediaRequest(file);
                    media.setOrdinal(item);
                    images.add(media);
                }


                Word word = wordService.add(rowNum, ordinal, script, language, dialect, elements, root, rank, text,sounds,images);
                results.add(word);
            }
        }

        List<WordDao> payload = modelMapper.map(results, List.class);

        ApiResult<List<WordDao>> apiResult = ApiResult.<List<WordDao>>builder()
                .success(true)
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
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

       Page<WordDao>  payloads = wordService.retrieveAll(page,size);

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
            payload = wordService.retrieveBySku(skuUuid).orElse(null);
        }else {
            Integer ordinalInt = Integer.parseInt(identifier);
            payload = wordService.retrieveByOrdinal(ordinalInt).orElse(null);
        }

        if(ObjectUtils.isEmpty(payload)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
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
