package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.SoundDto;
import com.saint.kris.entity.Sound;
import com.saint.kris.service.SoundService;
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
@RequestMapping("/sound")
public class SoundController extends BaseApi implements MediumApi<SoundDto> {
    private final SoundService service;
    private final ModelMapper modelMapper;

    public SoundController(NumericalConverter numericalConverter,
                           ObjectMapper objectMapper, SoundService service, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);

        this.service = service;
        this.modelMapper = modelMapper;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Sound> results = new ArrayList<>();

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                Integer rowNum = getNumeric(row,request.getSheet().getRow());;
                Integer ordinal = getNumeric(row,request.getSheet().getOrdinal());;

                byte[] payload = getPayload(ordinal,"sound");

                Sound sound = service.add(rowNum,ordinal,payload);

                results.add(sound);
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
    public ResponseEntity<ApiResult<SoundDto>> fetchBySku(
            @PathVariable UUID sku) {

        SoundDao dao = service.fetch(sku).orElseThrow();
        SoundDto dto = getObjectMapper().convertValue(dao, SoundDto.class);
//
//        dto.setUrl(getSoundUrl(dto.getSku()));
//
//        dto.getDialects().forEach(x-> x.setUrl(getDialectUrl(x.getSku())));
//        dto.getPayloads().forEach(x-> x.setUrl(getWordPayloadUrl(x.getSku())));

        ApiResult<SoundDto> apiResult = ApiResult.<SoundDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Collection<SoundDto>>> fetch(@RequestParam(name = "identifiers") Collection<UUID> identifiers) {

        return null;
    }


}
