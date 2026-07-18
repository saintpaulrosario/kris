package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.ImageService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.KeyValuePair;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.io.File;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("image")
@RequiredArgsConstructor
@Slf4j
public class ImageController extends BaseLoader {
    private final ModelMapper modelMapper;
    private final ImageService imageService;


    @PostMapping
    public ResponseEntity<ApiResult<Collection<List<ImageDao>>>> add(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer imageOrdinal = getNumeric(row,request.getRefSheet().getColumns().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getRefSheet().getColumns().getImage().getRank());
                Integer wordOrdinal = getNumeric(row,request.getRefSheet().getColumns().getWord().getOrdinal());

                ColumRequest rowSearch = ColumRequest.builder()
                        .word(KeyValuePair.builder()
                                .ordinal(wordOrdinal)
                                .build())
                        .build();
                //todo validate the existence of the word

                File file = getFile(imageOrdinal, "image").orElseThrow();
                //String description = getText(row, 5);
                MediaRequest mediaRequest = getMediaRequest(file);
                mediaRequest.setOrdinal(imageOrdinal);
                mediaRequest.setRank(imageRank);
                mediaRequest.setWord(wordOrdinal);
                Image image = imageService.add(mediaRequest);
                results.add(image);
            }
        }

            Collection<List<ImageDao>> payload = modelMapper.map(results, Collection.class);

            ApiResult<Collection<List<ImageDao>>> apiResult = ApiResult.<Collection<List<ImageDao>>>builder()
                    .payload(payload)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        }


    @PostMapping("example")
    public ResponseEntity<ApiResult<Collection<List<ImageDao>>>> addExample(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer imageOrdinal = getNumeric(row,request.getRefSheet().getColumns().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getRefSheet().getColumns().getImage().getRank());
                Integer exampleOrdinal = getNumeric(row,request.getRefSheet().getColumns().getExample().getOrdinal());
                Integer exampleRank = getNumeric(row,request.getRefSheet().getColumns().getExample().getRank());

                File file = getFile(imageOrdinal, "image").orElseThrow();
                //String description = getText(row, 5);
                MediaRequest mediaRequest = getMediaRequest(file);
                mediaRequest.setOrdinal(imageOrdinal);
                mediaRequest.setRank(imageRank);
                mediaRequest.setWord(exampleOrdinal);
                mediaRequest.setWordRank(exampleRank);
                Image image = imageService.addExample(mediaRequest);
                results.add(image);
            }
        }

        Collection<List<ImageDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<ImageDao>>> apiResult = ApiResult.<Collection<List<ImageDao>>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    //todo imageOrds and files are mapped index wise hence they must have same size
    @PostMapping(consumes = {
            MediaType.IMAGE_PNG_VALUE,
            MediaType.IMAGE_JPEG_VALUE,
            // MediaType.APPLICATION_OCTET_STREAM_VALUE,
            MediaType.MULTIPART_FORM_DATA_VALUE,
            "image/png;charset=UTF-8"
    })


    public ResponseEntity<ApiResult<List<ImageDao>>> add(@RequestPart(name = "file") List<MultipartFile> files,
                                                              @RequestParam(value = "images_ord") List<Integer> imagesOrds,
                                                              @RequestParam(value = "words_ord") List<Integer> wordsOrd,
                                                              @RequestParam(value = "words_sku", required = false) List<String> wordsSku,
                                                              @RequestParam(value = "sound_ord", required = false) List<Integer> soundsOrd,
                                                              @RequestParam(value = "sounds_sku", required = false) List<String> soundsSku,
                                                              @RequestParam(value = "searchBySku", required = false) boolean searchBySku) {
        try {

            if (files.size() != imagesOrds.size()) {
                //todo message: same number of files and imageOrd must be provided
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }

            // List<Image> results = imageService.addByOrdinalIdentifier(imagesOrds,wordsOrd,soundsOrd,files);

//           if(results.isEmpty()){
//               throw new AppException("",1,null);
//           }

            List<ImageDao> payloads = new ArrayList<>();

//           for(Image image: results){
//               var payload = modelMapper.map(image , ImageResponse.class);
//              String encoding = Base64.getEncoder().encodeToString(image.getPayload());
//               payload.setPayload(encoding);
//
//               payloads.add(payload);
//           }


            ApiResult<List<ImageDao>> apiResult = ApiResult.<List<ImageDao>>builder()
                    .success(true)
                    .payload(payloads)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ImageDao>> fetchBySku(
            @PathVariable(name = "identifier") UUID sku) {
        ImageDao result = imageService.fetch(sku).orElse(null);

        if (ObjectUtils.isEmpty(result)) {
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

//    // get image given the word's identifier
//    @GetMapping("{identifier}")
//    public ResponseEntity<ApiResult<List<ImageResponse>>> fetchByWordOrdinal(@PathVariable String identifier,
//                                                                             @RequestParam boolean ordinal,
//                                                                             @RequestParam boolean sku) {
//        List<ImageDao> results;
//        if (!(ordinal || sku)) {
//            Exception ex = new ImageNotFoundException("identifier type must be set");
//
//            ErrorResponse errorResponse = ErrorResponse
//                    .builder(ex, HttpStatus.BAD_REQUEST, ex.getMessage()).build();
//            throw new AppException("specify an identifier", errorResponse);
//        }
//        if (ordinal) {
//            int imageOrdinal = Integer.parseInt(identifier);
//            results = imageService.findByWordOrdinal(imageOrdinal);
//        } else {
//            UUID imageSku = UUID.fromString(identifier);
//            //results = imageService.findBySku(imageSku);
//        }
//
//
//        List<ImageResponse> payload = new ArrayList<>();
//
////        for(ImageDao image : results) {
////            var response = modelMapper.map(image, ImageResponse.class);
////            String encodedImage =  Base64.getEncoder().encodeToString(image.getPayload());
////            response.setPayload(encodedImage);
////
////            payload.add(response);
////        }
//
//        ApiResult<List<ImageResponse>> apiResult = ApiResult.<List<ImageResponse>>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }
}