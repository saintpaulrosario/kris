package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.AudioDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.AudioDto;
import com.saint.kris.entity.Audio;
import com.saint.kris.service.AudioService;
import com.saint.kris.web.api.AudioApi;
import com.saint.kris.web.api.BaseApi;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/audio")
public class AudioController extends AudioApi {
    private final AudioService service;
    private final ModelMapper modelMapper;

    public AudioController(NumericalConverter numericalConverter,
                           ObjectMapper objectMapper, AudioService service, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);

        this.service = service;
        this.modelMapper = modelMapper;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Audio> results = new ArrayList<>();

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                Integer rowNum = getNumeric(row,request.getSheet().getRow());;
                Integer ordinal = getNumeric(row,request.getSheet().getOrdinal());;

                byte[] payload = getPayload(ordinal,"sound");

                Audio audio = service.add(rowNum,ordinal,payload);

                results.add(audio);
            }
        }

        Collection<IdentifierDto> dto = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );

        ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<AudioDto>> fetchBySku(
            @PathVariable UUID sku) {

        AudioDao dao = service.fetch(sku).orElseThrow();
        AudioDto dto = getObjectMapper().convertValue(dao, AudioDto.class);
//
//        dto.setUrl(getSoundUrl(dto.getSku()));
//
//        dto.getDialects().forEach(x-> x.setUrl(getDialectUrl(x.getSku())));
//        dto.getPayloads().forEach(x-> x.setUrl(getWordPayloadUrl(x.getSku())));

        ApiResult<AudioDto> apiResult = ApiResult.<AudioDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Collection<AudioDto>>> fetch(@RequestParam(name = "identifiers") Collection<UUID> identifiers) {

        return null;
    }


}
