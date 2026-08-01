package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.model.Types;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("dialect")
public class DialectController extends WordApi<DialectDao,DialectDao,DialectDao,DialectDao,DialectDao> {


    public DialectController(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectDao>>> add(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<DialectDao>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<DialectDao>>> fetchAll(Integer page, Integer size, Types maya) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<DialectDao>> fetchPayload(UUID sku) {
        return null;
    }
}
