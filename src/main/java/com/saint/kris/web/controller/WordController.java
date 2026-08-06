package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("word")
public class WordController extends WordApi<WordDto, TextDto, ContentDto, PayloadDto,TraitDto> {
    public WordController(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<WordDto>> fetch(UUID identifier) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> addImage(DocumentRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDto>>> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<TextDto>> fetchText(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<ContentDto>> fetchContent(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<PayloadDto>> fetchPayload(UUID sku) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> update(DocumentRequest request) {
        return null;
    }
}
