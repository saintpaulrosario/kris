package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.ImageService;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.MediumApi;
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
import org.springframework.beans.factory.annotation.Value;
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
public class ImageController extends BaseLoader implements MediumApi<Image,ImageDao> {
    private final ModelMapper modelMapper;
    private final MediumFacade<Image,ImageDao> imageService;

//    @Value("${image.example.extension.anime}")
//    private List<String> allowedExtensions;


    @PostMapping
    @Override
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
//                String extension = getExtension(file);
//
//                if(!allowedExtensions.contains(extension)){
//                    throw new RuntimeException("not an allowed extension for an example");
//                }

                //String description = getText(row, 5);
                MediaRequest mediaRequest = getMediaRequest(file);
                mediaRequest.setOrdinal(imageOrdinal);
                mediaRequest.setRank(imageRank);
                mediaRequest.setWord(exampleOrdinal);
                mediaRequest.setWordRank(exampleRank);
                Image image = imageService.addExample(mediaRequest);
                results.add(image);
                // validate that image is animated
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


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ImageDao>> fetchBySku(
            @PathVariable(name = "identifier") UUID sku) {
        ImageDao result = imageService.fetch(sku).orElse(null);

        if (ObjectUtils.isEmpty(result)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        ApiResult<ImageDao> apiResult = ApiResult.<ImageDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

}