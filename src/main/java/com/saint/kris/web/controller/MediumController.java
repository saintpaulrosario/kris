package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.MediumDto;
import com.saint.kris.service.MediumService;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("medium")
public class MediumController extends MediumApi<MediumDto> {
    private final MediumService service;

    public MediumController(NumericalConverter numericalConverter, ObjectMapper objectMapper, MediumService service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @GetMapping("{identifiers}")
    @Override
    public ResponseEntity<ApiResult<MediumDto>> fetchBySku(@PathVariable(name = "identifier") UUID sku) {
        MediumDao dao = service.fetch(sku).orElseThrow();
        MediumDto dto = getObjectMapper().convertValue(dao,MediumDto.class);

        ApiResult<MediumDto> apiResult = ApiResult.<MediumDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Collection<MediumDto>>> fetch(@RequestParam(required = false,name = "identifiers") Collection<UUID> identifiers) {
        Collection<MediumDao> dao;
        if(CollectionUtils.isEmpty(identifiers)){
            dao = service.fetch();
        }else {

             dao = service.fetch(identifiers);
        }

        Collection<MediumDto> dto = getObjectMapper().convertValue(dao, new TypeReference<>() {});

        ApiResult<Collection<MediumDto>> apiResult = ApiResult.<Collection<MediumDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
