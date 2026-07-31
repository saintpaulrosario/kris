package com.saint.kris.web.controller;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.WordPayload;
import com.saint.kris.model.Types;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("script")
public class ScriptController extends WordApi<ScriptDao,ScriptDao,ScriptDao,ScriptDao,ScriptDao> {


    public ScriptController(NumericalConverter numericalConverter, ModelMapper modelMapper) {
        super(numericalConverter, modelMapper);
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDao>>> add(
           @RequestBody DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<ScriptDao>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<ScriptDao>>> fetchAll(Integer page, Integer size, Types maya) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ScriptDao>> fetchPayload(UUID sku) {
        return null;
    }
}
