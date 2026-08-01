package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseApi;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/sound")
public class SoundController extends BaseApi implements MediumApi<Sound,SoundDao> {
    private final MediumFacade<Sound,SoundDao> service;

    public SoundController(NumericalConverter numericalConverter, ObjectMapper objectMapper, MediumFacade<Sound, SoundDao> service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<MediumDao>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Sound> results = new ArrayList<>();

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                Integer rowNum = getNumeric(row, request.getSheet().getSound().getRow());
                Integer ordinal = getNumeric(row, request.getSheet().getSound().getOrdinal());
                Integer rank = getNumeric(row, request.getSheet().getSound().getRank());

                byte[] payload = getPayload(ordinal,"sound");

                Sound sound = service.add(rowNum,ordinal,rank,payload);

                results.add(sound);
            }
        }

       // Collection<MediumDao> payload = getObjectMapper.(results,List.class);


        ApiResult<Collection<MediumDao>> apiResult =
                ApiResult.<Collection<MediumDao>>builder()
                        .payload(null)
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
