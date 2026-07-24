package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Image;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.*;
import java.util.stream.Collectors;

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
    public ResponseEntity<ApiResult<Collection<MediumDao>>> add(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getColumns().getImage().getOrdinal());
                Integer rank = getNumeric(row,request.getSheet().getColumns().getImage().getRank());
                Integer rowNum = getNumeric(row,request.getSheet().getColumns().getImage().getRow());
                byte[] payload = getPayload(ordinal,"image");

                Image image = imageService.add(rowNum,ordinal,rank,payload);
                results.add(image);
            }
        }

            Collection<MediumDao> payload = modelMapper.map(results, Collection.class);

            ApiResult<Collection<MediumDao>> apiResult = ApiResult.<Collection<MediumDao>>builder()
                    .payload(payload)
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