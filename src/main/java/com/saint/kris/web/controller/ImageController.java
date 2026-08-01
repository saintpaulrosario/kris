package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Image;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseApi;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.*;

@RestController
@RequestMapping("image")
@Slf4j
public class ImageController extends BaseApi implements MediumApi<Image,ImageDao> {
    private final MediumFacade<Image,ImageDao> imageService;

    public ImageController(NumericalConverter numericalConverter, ObjectMapper objectMapper, MediumFacade<Image, ImageDao> imageService) {
        super(numericalConverter, objectMapper);
        this.imageService = imageService;
    }


//    @Value("${image.example.extension.anime}")
//    private List<String> allowedExtensions;


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<MediumDao>>> add(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getImage().getOrdinal());
                Integer rank = getNumeric(row,request.getSheet().getImage().getRank());
                Integer rowNum = getNumeric(row,request.getSheet().getImage().getRow());
                byte[] payload = getPayload(ordinal,"image");

                Image image = imageService.add(rowNum,ordinal,rank,payload);
                results.add(image);
            }
        }

            //Collection<MediumDao> payload = getModelMapper().map(results, Collection.class);

            ApiResult<Collection<MediumDao>> apiResult = ApiResult.<Collection<MediumDao>>builder()
                    .payload(null)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        }




    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ImageDao>> fetchBySku(
            @PathVariable(name = "identifier") UUID sku) {
        ImageDao result = imageService.fetch(sku).orElseThrow();

        ApiResult<ImageDao> apiResult = ApiResult.<ImageDao>builder()
                .payload(result)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

}