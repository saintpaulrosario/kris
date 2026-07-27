package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.exception.AppException;
import com.saint.kris.service.ContentFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.ContentApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ValidationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.lang.reflect.Type;
import java.util.*;

@RestController
@RequestMapping("content")
@RequiredArgsConstructor
@Slf4j
public class ContentController extends BaseLoader implements ContentApi<Content,ContentDao> {
    private final ContentFacade<Content,ContentDao, Text> contentService;
    private final ModelMapper modelMapper;


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Page<ContentDao>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {

        Page<ContentDao> payloads =  contentService.fetchAll(page,size);

        ApiResult<Page<ContentDao>> apiResult = ApiResult.<Page<ContentDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @Override
    @PostMapping
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody DocumentRequest request) {
        Set<ConstraintViolation<DocumentRequest>> errors = new HashSet<>();

       // ConstraintViolation constraintViolation = new ConstraintViolation();

        if (!errors.isEmpty()) {
            throw new ValidationException(errors.toString());
        }

        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Sheet words = getByName(request.getReference().getName(), request.getScript(), request.getVersion());
        Collection<Content> results = new ArrayList<>();
        ColumRequest columRequest = request.getSheet();

        //Map<String,Integer> converter = numericalConverter.convert(request.getConverter());
        for(Row content : sheet){
            if(!isRowEmpty(content)){
                Integer rowNum = getNumeric(content, columRequest.getWord().getRow());
                Integer ordinal = getNumeric(content, columRequest.getWord().getOrdinal());
                Integer rank = getNumeric(content, columRequest.getWord().getRank());
                Integer language = getNumeric(content, columRequest.getLanguage().getOrdinal());
                Integer dialect = getNumeric(content, columRequest.getDialect().getOrdinal());

                Row word = fetchRow(rowNum,words,request.getReference());
                Integer script = getNumeric(word,request.getReference().getScript().getOrdinal());
                String text = getText(word,request.getReference().getWord().getText());

                Content result = contentService.add(ordinal,rank,script,language,dialect,text);
                results.add(result);
            }
        }

        Type targetType = new TypeToken<Collection<IdentifierResponse>>() {}.getType();

        Collection<IdentifierResponse> payloads = modelMapper.map(results, targetType);

        for (IdentifierResponse item : payloads) {
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/word/{sku}")
                    .buildAndExpand(item.getSku())
                    .toUriString();

            item.setUrl(url);
        }



        ApiResult<Collection<IdentifierResponse>> apiResult = ApiResult.<Collection<IdentifierResponse>>builder()
                .success(true)
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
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
