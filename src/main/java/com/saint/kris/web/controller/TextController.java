//package com.saint.kris.web.controller;
//
//import com.saint.kris.dao.TextDao;
//import com.saint.kris.entity.Text;
//import com.saint.kris.entity.Word;
//import com.saint.kris.exception.AppException;
//import com.saint.kris.service.TextFacade;
//import com.saint.kris.service.TextService;
//import com.saint.kris.web.api.TextApi;
//import com.saint.kris.web.response.ApiResult;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.util.StringUtils;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("text")
//@RequiredArgsConstructor
//public class TextController implements TextApi<Text,TextDao> {
//    private final TextFacade<Word,Text,TextDao> service;
//
//    @GetMapping
//    public ResponseEntity<ApiResult<Collection<TextDao>>> retrieveAll() {
//        var payload = service.fetchAll();
//
//        ApiResult<Collection<TextDao>> apiResult = ApiResult.<Collection<TextDao>>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }
//
//    @GetMapping("{identifier}")
//    public ResponseEntity<ApiResult<TextDao>> retrieveByIdentifier(
//            @PathVariable UUID identifier) {
//
//
//        TextDao payload = service.fetch(identifier)
//                .orElseThrow(()-> new RuntimeException("not found"));
//
//        ApiResult<TextDao> apiResult = ApiResult.<TextDao>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }
//}
