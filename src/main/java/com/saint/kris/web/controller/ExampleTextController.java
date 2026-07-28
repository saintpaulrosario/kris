package com.saint.kris.web.controller;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.service.TextFacade;
import com.saint.kris.web.api.TextApi;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("text/example")
@RequiredArgsConstructor
public class ExampleTextController  implements TextApi<ExampleText, ExampleTextDao> {
    private final TextFacade<Example,ExampleText,ExampleTextDao> service;

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ExampleTextDao>> retrieveByIdentifier(
            @PathVariable UUID identifier) {


        ExampleTextDao payload = service.fetch(identifier)
                .orElseThrow(()-> new RuntimeException("not found"));

        ApiResult<ExampleTextDao> apiResult = ApiResult.<ExampleTextDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    public ResponseEntity<ApiResult<Page<ExampleTextDao>>> fetchAll(Integer page, Integer size) {
        return null;
    }
}
