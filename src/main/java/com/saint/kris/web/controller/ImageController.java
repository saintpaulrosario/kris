package com.saint.kris.web.controller;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Image;
import com.saint.kris.exception.AppException;
import com.saint.kris.exception.ImageNotFoundException;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.ImageService;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.ImageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;
import org.apache.commons.compress.compressors.gzip.GzipUtils;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartRequest;

import java.io.File;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("image")
@RequiredArgsConstructor
@Slf4j
public class ImageController{
    private final ModelMapper modelMapper;
    private final ImageService imageService;

    //todo imageOrds and files are mapped index wise hence they must have same size
    @PostMapping(consumes = {
            MediaType.IMAGE_PNG_VALUE,
            MediaType.IMAGE_JPEG_VALUE,
           // MediaType.APPLICATION_OCTET_STREAM_VALUE,
            MediaType.MULTIPART_FORM_DATA_VALUE,
            "image/png;charset=UTF-8"
    })
//    public ResponseEntity<ApiResult<List<ImageResponse>>> add(@RequestPart(name = "file") List<MultipartFile> files,
//                                                        @RequestParam(value = "images_ord") List<Integer> imagesOrds,
//                                                        @RequestParam(value = "words_ord") List<Integer> wordsOrd,
//                                                        @RequestParam(value = "words_sku",required = false) List<String> wordsSku,
//                                                        @RequestParam(value = "sound_ord",required = false) List<Integer> soundsOrd,
//                                                        @RequestParam(value = "sounds_sku",required = false) List<String> soundsSku,
//                                                        @RequestParam(value = "searchBySku",required = false) boolean searchBySku) {
//        try {
//
//            if(files.size() != imagesOrds.size()){
//                //todo message: same number of files and imageOrd must be provided
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//            }
//
//            List<Image> results = imageService.addByOrdinalIdentifier(imagesOrds,wordsOrd,soundsOrd,files);
//
//           if(results.isEmpty()){
//               throw new AppException("",1,null);
//           }
//
//           List<ImageResponse> payloads = new ArrayList<>();
//
//           for(Image image: results){
//               var payload = modelMapper.map(image , ImageResponse.class);
//              String encoding = Base64.getEncoder().encodeToString(image.getPayload());
//               payload.setPayload(encoding);
//
//               payloads.add(payload);
//           }
//
//
//            ApiResult<List<ImageResponse>> apiResult = ApiResult.<List<ImageResponse>>builder()
//                    .success(true)
//                    .payload(payloads)
//                    .build();
//
//            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//        }catch (Exception ex){
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//        }
//
//    }

    @GetMapping("{identifier}/identifier")
    public ResponseEntity<ApiResult<ImageDao>> fetchBySku(
            @PathVariable  String identifier,
            @RequestParam(name = "sku",required = false) boolean sku,
            @RequestParam(name="ordinal",required = false) boolean ordinal) {
        //  todo not throw exception using handler.. create custom exceptions class

        ImageDao result;
        if((ordinal && sku) || !(ordinal || sku)){
            throw new AppException("only one of ordinal or  sku must be set tot true",122,null);
        }

        if(ordinal){
            Integer parseInt = Integer.parseInt(identifier);
            result = imageService.findByOrdinal(parseInt).orElse(null);
        }else{
            result = imageService.findBySku(identifier).orElse(null);
        }

        if(ObjectUtils.isEmpty(result)){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
       // maybe use gzip to compress the payload
       // GzipCompressorInputStream
       // var payload = modelMapper.map(result, ImageResponse.class);
       // String encoding = Base64.getEncoder().encodeToString(result.getPayload());
       // payload.setPayload(encoding);

        ApiResult<ImageDao> apiResult = ApiResult.<ImageDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    // get image given the word's identifier
    @GetMapping("{identifier}/word")
    public ResponseEntity<ApiResult<List<ImageResponse>>> fetchByWordOrdinal(@PathVariable Object identifier,
                                                                                 @RequestParam boolean ordinal,
                                                                             @RequestParam boolean sku) {
        List<ImageDao> results;
        if (!(ordinal || sku)){
            Exception ex = new ImageNotFoundException("identifier type must be set");

            ErrorResponse errorResponse = ErrorResponse
                    .builder(ex,HttpStatus.BAD_REQUEST, ex.getMessage()).build();
            throw new AppException("specify an identifier",122,errorResponse);
        }
        if (ordinal){
            int wordOrdinal = (Integer) identifier;
            results = imageService.findByWordOrdinal(wordOrdinal);
        } else {
            String wordSku = (String) identifier;
            results = imageService.findByWordSku(wordSku);
        }

        //todo refactor
        if(results.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        List<ImageResponse> payload = new ArrayList<>();

//        for(ImageDao image : results) {
//            var response = modelMapper.map(image, ImageResponse.class);
//            String encodedImage =  Base64.getEncoder().encodeToString(image.getPayload());
//            response.setPayload(encodedImage);
//
//            payload.add(response);
//        }

        ApiResult<List<ImageResponse>> apiResult = ApiResult.<List<ImageResponse>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}