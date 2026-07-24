package com.saint.kris.web.controller;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sound")
@RequiredArgsConstructor
public class SoundController extends BaseLoader implements MediumApi<Sound,SoundDao> {
    private final MediumFacade<Sound,SoundDao> service;
    private final ModelMapper modelMapper;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<MediumDao>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Sound> results = new ArrayList<>();

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                Integer rowNum = getNumeric(row, request.getSheet().getColumns().getSound().getRow());
                Integer ordinal = getNumeric(row, request.getSheet().getColumns().getSound().getOrdinal());
                Integer rank = getNumeric(row, request.getSheet().getColumns().getSound().getRank());

                byte[] payload = getPayload(ordinal,"sound");

                Sound sound = service.add(rowNum,ordinal,rank,payload);

                results.add(sound);
            }
        }

        Collection<MediumDao> payload = modelMapper.map(results,List.class);


        ApiResult<Collection<MediumDao>> apiResult =
                ApiResult.<Collection<MediumDao>>builder()
                        .payload(payload)
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<SoundDao>> fetchBySku(
            @PathVariable UUID identifier) {

        SoundDao result = service.fetch(identifier).orElseThrow();

        ApiResult<SoundDao> apiResult = ApiResult.<SoundDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


}
