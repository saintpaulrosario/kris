package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.service.SoundService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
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
public class SoundController extends BaseLoader implements MediumApi<Sound,SoundDao> {
    private final MediumFacade<Sound,SoundDao> service;
    private final ModelMapper modelMapper;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<List<SoundDao>>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Sound> results = new ArrayList<>();

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                int soundOrdinal = getNumeric(row, request.getRefSheet().getColumns().getSound().getOrdinal());
                Integer soundRank = getNumeric(row, request.getRefSheet().getColumns().getSound().getRank());
                int wordOrdinal = getNumeric(row, request.getRefSheet().getColumns().getWord().getOrdinal());
                int wordRank = getNumeric(row, request.getRefSheet().getColumns().getWord().getRank());
                int languageOrdinal = getNumeric(row, request.getRefSheet().getColumns().getLanguage().getOrdinal());
                int dialectOrdinal = getNumeric(row, request.getRefSheet().getColumns().getDialect().getOrdinal());

                File file = getFile(soundOrdinal, "sound").orElseThrow();
                MediaRequest mediaRequest = getMediaRequest(file);
                mediaRequest.setOrdinal(soundOrdinal);
                mediaRequest.setDialect(dialectOrdinal);
                mediaRequest.setLanguage(languageOrdinal);
                mediaRequest.setRank(soundRank);
                mediaRequest.setWord(wordOrdinal);
                mediaRequest.setWordRank(wordRank);

                Sound sound = service.add(mediaRequest);

                results.add(sound);
            }
        }


        Collection<List<SoundDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<SoundDao>>> apiResult = ApiResult.<Collection<List<SoundDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<SoundDao>> fetchBySku(
            @PathVariable UUID identifier) {

        SoundDao result = service.fetch(identifier).orElseThrow();

        ApiResult<SoundDao> apiResult = ApiResult.<SoundDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


}
