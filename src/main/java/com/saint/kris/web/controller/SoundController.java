package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.InstrumentDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Instrument;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        Map<Integer, Set<Integer>> references = getReferenceMapping(sheet, request.getReferenceCol());

        Sheet words = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());

        Collection<List<Sound>> results = new ArrayList<>();

        for(Integer imageOrdinal : references.keySet()){
            Set<Integer> referredWords = references.get(imageOrdinal);
            Collection<Row> rows = getReferredRows(words, referredWords, 1);
            List<Sound> result = new ArrayList<>();

            for(Row row : rows){
                int wordOrdinal = getNumeric(row, request.getOrdinal());
                int dialect = getNumeric(row, request.getDialect());
                int rank = getNumeric(row, request.getRank());
                int script = getNumeric(row, request.getScript());
                File file = getFile(imageOrdinal, "sound").orElseThrow();
                try {
                    MediaRequest mediaRequest = getMediaRequest(file);
                    mediaRequest.setOrdinal(imageOrdinal);
                    mediaRequest.setDialect(dialect);
                    mediaRequest.setScript(script);
                    mediaRequest.setRank(rank);
                    mediaRequest.setTarget(wordOrdinal);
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

}
