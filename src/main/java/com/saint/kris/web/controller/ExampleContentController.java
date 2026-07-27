package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.ExampleContent;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.model.Types;
import com.saint.kris.service.ContentFacade;
import com.saint.kris.web.api.ContentApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("content/example")
@RequiredArgsConstructor
public class ExampleContentController implements ContentApi<ExampleContent, ExampleContentDao> {
    private final ContentFacade<ExampleContent, ExampleContentDao, ExampleText> service;

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleContentDao>> retrieveByIdentifier(@PathVariable UUID identifier) {
        ExampleContentDao payload =  service.fetch(identifier).orElseThrow();

        ApiResult<ExampleContentDao> apiResult = ApiResult.<ExampleContentDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.ok(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Page<ExampleContentDao>>> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(DocumentRequest request) {
        return null;
    }

}
