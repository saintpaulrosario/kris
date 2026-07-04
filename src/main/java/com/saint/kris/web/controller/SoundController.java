package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.SoundService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/sound")
@RequiredArgsConstructor
public class SoundController extends BaseLoader {
    private final SoundService soundService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<ApiResult<Collection<List<SoundDao>>>> add(@RequestBody @Valid WordRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheetName(), request.getLanguage(), request.getVersion());
        Map<Integer, Collection<Integer>> references = getReferenceMapping(sheet, request.getReferenceCol());
        Map<Integer, Collection<Integer>> rankReferences = getReferenceMapping(sheet, 4);

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());

        Collection<List<Sound>> results = new ArrayList<>();

        for(Integer soundOrdinal : references.keySet()){
            Collection<Integer> referredWordsOrdinal = references.get(soundOrdinal);
            Collection<Integer> referredRanks = references.get(soundOrdinal);

            Collection<Row> rows = getReferredRows(words, referredWordsOrdinal, 1);
            List<Sound> result = new ArrayList<>();

            for(Row row : rows){
                int payloadOrdinal = getNumeric(row, request.getOrdinal());
                int dialect = getNumeric(row, request.getDialect());
                int rank = getNumeric(row, request.getRank());
                int script = getNumeric(row, request.getScript());

                if(!rankReferences.containsKey(payloadOrdinal)){

                }

                File file = getFile(soundOrdinal, "sound").orElseThrow();
                try {
                    MediaRequest mediaRequest = getMediaRequest(file);
                    mediaRequest.setOrdinal(soundOrdinal);
                    mediaRequest.setDialect(dialect);
                    mediaRequest.setScript(script);
                    mediaRequest.setRank(rank);
                    mediaRequest.setWord(payloadOrdinal);
                    Sound sound = soundService.add(mediaRequest);

                    result.add(sound);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            results.add(result);
        }

        Collection<List<SoundDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<SoundDao>>> apiResult = ApiResult.<Collection<List<SoundDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<SoundDao>> fetchBySku(
            @PathVariable String identifier,
            @RequestParam(name = "sku", required = false) boolean sku,
            @RequestParam(name = "ordinal", required = false) boolean ordinal) {

        SoundDao result;
        if ((ordinal && sku) || !(ordinal || sku)) {
            //throw new AppException("only one of ordinal or  sku must be set tot true",null,null);
            throw new RuntimeException("only one of ordinal or  sku must be set tot true");
        }

        if (ordinal) {
            Integer parseInt = Integer.parseInt(identifier);
            result = soundService.findByOrdinal(parseInt).orElse(null);
        } else {
            UUID imageSku = UUID.fromString(identifier);
            result = soundService.findBySku(imageSku).orElse(null);
        }

        if (ObjectUtils.isEmpty(result)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        // maybe use gzip to compress the payload
        // GzipCompressorInputStream
        // var payload = modelMapper.map(result, ImageResponse.class);
        // String encoding = Base64.getEncoder().encodeToString(result.getPayload());
        // payload.setPayload(encodin

        ApiResult<SoundDao> apiResult = ApiResult.<SoundDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }



}
