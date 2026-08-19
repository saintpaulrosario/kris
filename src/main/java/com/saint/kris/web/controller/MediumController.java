package com.saint.kris.web.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.MediumDto;
import com.saint.kris.service.MediumService;
import com.saint.kris.web.api.BaseApi;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("medium")
public class MediumController extends BaseApi implements MediumApi<MediumDto> {
    private final MediumService service;

    public MediumController(NumericalConverter numericalConverter, ObjectMapper objectMapper, MediumService service) {
        super(numericalConverter, objectMapper);
        this.service = service;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<MediumDto>> fetchBySku(UUID sku) {
        return null;
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Collection<MediumDto>>> fetch(@RequestParam(required = false,name = "identifiers") Collection<String> identifiers) {
        Collection<MediumDao> dao;
        if(CollectionUtils.isEmpty(identifiers)){
            dao = service.fetch();
        }else {
            List<UUID> ids = identifiers.stream().map(UUID::fromString).toList();
             dao = service.fetch(ids);
        }

        Collection<MediumDto> dto = getObjectMapper().convertValue(dao, new TypeReference<>() {});

        ApiResult<Collection<MediumDto>> apiResult = ApiResult.<Collection<MediumDto>>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
