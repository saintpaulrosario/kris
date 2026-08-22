package com.saint.kris.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.ImageDto;
import com.saint.kris.entity.Image;
import com.saint.kris.service.ImageService;
import com.saint.kris.web.api.BaseApi;
import com.saint.kris.web.api.ImageApi;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.*;

@RestController
@RequestMapping("image")
@Slf4j
public class ImageController extends ImageApi{
    private final ImageService service;
    private final ModelMapper modelMapper;

    public ImageController(NumericalConverter numericalConverter, ObjectMapper objectMapper, ImageService service, ModelMapper modelMapper) {
        super(numericalConverter, objectMapper);
        this.service = service;
        this.modelMapper = modelMapper;
    }


//    @Value("${image.example.extension.anime}")
//    private List<String> allowedExtensions;


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getOrdinal());
                Integer rowNum = getNumeric(row,request.getSheet().getRow());
                byte[] payload = getPayload(ordinal,"image");

                Image image = service.add(rowNum,ordinal,payload);
                results.add(image);
            }
        }

        Collection<IdentifierDto> dto = modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierDto>>() {}.getType()
        );


            ApiResult<Collection<IdentifierDto>> apiResult = ApiResult.<Collection<IdentifierDto>>builder()
                    .payload(dto)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        }


    @GetMapping("{identifier}")
    public ResponseEntity<ApiResult<ImageDto>> fetchBySku(
            @PathVariable(name = "identifier") UUID sku) {
        ImageDao dao = service.fetch(sku).orElseThrow();
        ImageDto dto = getObjectMapper().convertValue(dao, ImageDto.class);
//
//        dto.setUrl(getImageUrl(dto.getSku()));
//
//        dto.getWords().forEach(x-> x.setUrl(getWordUrl(x.getSku())));

        ApiResult<ImageDto> apiResult = ApiResult.<ImageDto>builder()
                .payload(dto)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping
    @Override
    public ResponseEntity<ApiResult<Collection<ImageDto>>> fetch(Collection<UUID> identifiers) {
        return null;
    }

}