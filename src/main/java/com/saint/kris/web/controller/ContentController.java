package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Content;
import com.saint.kris.exception.AppException;
import com.saint.kris.service.ContentFacade;
import com.saint.kris.web.api.ContentApi;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("content")
@RequiredArgsConstructor
@Slf4j
public class ContentController implements ContentApi<Content,ContentDao> {
    private final ContentFacade<Content,ContentDao> contentService;

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Page<ContentDao>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {

        Page<ContentDao>  payloads = payloads = contentService.fetchAll(page,size);

        ApiResult<Page<ContentDao>> apiResult = ApiResult.<Page<ContentDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<ContentDao>> retrieveByIdentifier(
            @PathVariable UUID identifier
    ) {
        ContentDao payload = contentService.fetch(identifier).orElseThrow(()-> new AppException("content not found", null));

        var apiResult = ApiResult.<ContentDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    // retrive contents based on text identifier
    //@GetMapping("{textIdentifier}/text/{script}/script/{lang}/lang/{dialect}/dialect")
//    @GetMapping("text/{textIdentifier}")
//    public ResponseEntity<ApiResult<List<ContentDao>>> retrieveByText(@PathVariable String textIdentifier,
//                                                                @RequestParam(required = false) boolean sku,
//                                                               @RequestParam(required = false) boolean ordinal) {
//        if((ordinal && sku) || !(ordinal || sku)){
//            throw new AppException("only one of ordinal or  sku must be set tot true",null);
//        }
//        UUID textSku = UUID.fromString(textIdentifier);
//        List<ContentDao> payload = contentService.retrieveByTextSku(textSku);
//
//        if(payload.isEmpty()){
//            return ResponseEntity.noContent().build();
//        }
//        var apiResult = ApiResult.<List<ContentDao>>builder()
//                .payload(payload)
//                .build();
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }

    // retrieve contents based on ordinal,row identifier
//    @GetMapping("{identifier}")
//    //@GetMapping("{textIdentifier}/text/{script}/script/{lang}/lang/{dialect}/dialect")
//    public ResponseEntity<ApiResult<List<ContentDao>>> retrieveIdentifier(@PathVariable Integer identifier,
//                                                                    @RequestParam(required = false) Integer row,
//                                                                          @RequestParam(required = false)  Integer lang,
//                                                                          @RequestParam(required = false)  Integer script,
//                                                                          @RequestParam(required = false)  Integer dialect) {
////        List<ContentDao> payload = null;
////        if(!ObjectUtils.isEmpty(row) && !ObjectUtils.isEmpty(ordinal)){
////            payload = contentService.retrieveByOrdinalAndRow(ordinal, row);
////        }
////        else if(!ObjectUtils.isEmpty(ordinal)){
////            payload = contentService.retrieveOrdinal(ordinal);
////        }else{
////            payload = contentService.retrieveByRow(row);
////        }
////
////        if(payload.isEmpty()){
////            return ResponseEntity.noContent().build();
////        }
////
////        var apiResult = ApiResult.<List<ContentDao>>builder()
////                .payload(payload)
////                .build();
////        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
////
//        return null;
//    }
}
