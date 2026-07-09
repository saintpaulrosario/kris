package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.*;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("word")
@RequiredArgsConstructor
public class WordController extends BaseLoader implements WordApi {
    private final ModelMapper modelMapper;
    private final WordService wordService;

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
                List<Integer> sound = getNumericList(row, request.getSound());
                List<Integer> image = getNumericList(row, request.getImage());

                List<MediaRequest> sounds = new ArrayList<>();
                List<MediaRequest> images = new ArrayList<>();

                if(!sound.isEmpty()){
                    for(Integer item: sound){
                        File file = getFile(item,"sound").orElseThrow();
                        MediaRequest media = getMediaRequest(file);
                        media.setOrdinal(item);
                        sounds.add(media);
                    }
                }

                if(!image.isEmpty()){
                    for(Integer item: sound){
                        File file = getFile(item,"image").orElseThrow();
                        MediaRequest media = getMediaRequest(file);
                        media.setOrdinal(item);
                        images.add(media);
                    }
                }


                //MessageDigest digest = MessageDigest.getInstance("SHA-256");


                String text = getText(row, request.getPayload());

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
    public ResponseEntity<ApiResult<List<WordDao>>> retrieveAll() {
        List<WordDao> payload = wordService.retrieveAll();
        var apiResult = ApiResult.<List<WordDao>>builder().payload(payload).build();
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

        var apiResult = ApiResult.<WordDao>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }

}
