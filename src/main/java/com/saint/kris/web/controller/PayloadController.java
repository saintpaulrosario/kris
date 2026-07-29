//package com.saint.kris.web.controller;
//
//import com.saint.kris.dao.PayloadDao;
//import com.saint.kris.entity.Payload;
//import com.saint.kris.entity.Word;
//import com.saint.kris.service.PayloadFacade;
//import com.saint.kris.web.api.BaseLoader;
//import com.saint.kris.web.api.PayloadApi;
//import com.saint.kris.web.request.DocumentRequest;
//import com.saint.kris.web.response.ApiResult;
//import lombok.RequiredArgsConstructor;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.modelmapper.ModelMapper;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("payload")
//@RequiredArgsConstructor
//public class PayloadController extends BaseLoader implements PayloadApi<Payload,PayloadDao> {
//    private final PayloadFacade<Word,Payload,PayloadDao> payloadService;
//    private final ModelMapper modelMapper;
//
//
//
//    @GetMapping
//    public ResponseEntity<ApiResult<Collection<PayloadDao>>> retrieveAll() {
//        Collection<PayloadDao> payloads = payloadService.fetchAll();
//
//        ApiResult<Collection<PayloadDao>> apiResult = ApiResult.<Collection<PayloadDao>>builder().payload(payloads).build();
//
//        return ResponseEntity.ok(apiResult);
//    }
//
//
//    @GetMapping("{identifier}")
//    public ResponseEntity<ApiResult<PayloadDao>> fetch(@PathVariable UUID identifier) {
//
//        PayloadDao payload = payloadService.fetch(identifier).orElseThrow();
//        ApiResult<PayloadDao> apiResult = ApiResult.<PayloadDao>builder().payload(payload).build();
//
//        return ResponseEntity.ok(apiResult);
//    }
//
//    @PutMapping
//    @Override
//    public ResponseEntity<ApiResult<Collection<List<PayloadDao>>>> addSound(DocumentRequest request) {
//        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
//
//        Collection<Payload> results = new ArrayList<>();
//
//        for(Row row: sheet){
//            if(!isRowEmpty(row)){
//                Integer imageOrdinal = getNumeric(row,request.getSheet().getSound().getOrdinal());
//                Integer imageRank = getNumeric(row,request.getSheet().getSound().getRank());
//                Integer exampleOrdinal = getNumeric(row,request.getSheet().getExample().getOrdinal());
//                Integer exampleRank = getNumeric(row,request.getSheet().getExample().getRank());
//                Integer dialect = getNumeric(row,request.getSheet().getDialect().getOrdinal());
//
//                Payload payload =  payloadService.add(exampleOrdinal, exampleRank, imageOrdinal,imageRank,dialect);
//                results.add(payload);
//            }
//        }
//
//        Collection<List<PayloadDao>> payload = modelMapper.map(results, Collection.class);
//
//        ApiResult<Collection<List<PayloadDao>>> apiResult = ApiResult.<Collection<List<PayloadDao>>>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//    }
//}
