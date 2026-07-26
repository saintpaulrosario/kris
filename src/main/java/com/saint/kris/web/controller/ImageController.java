package com.saint.kris.web.controller;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Image;
import com.saint.kris.service.MediumFacade;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.MediumApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import jakarta.servlet.http.HttpServletRequest;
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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.DefaultUriBuilderFactory;
import org.springframework.web.util.UriBuilder;


import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("image")
@RequiredArgsConstructor
@Slf4j
public class ImageController extends BaseLoader implements MediumApi<Image,ImageDao> {
    private final ModelMapper modelMapper;
    private final MediumFacade<Image,ImageDao> imageService;
    private final HttpServletRequest httpServletRequest;

//    @Value("${image.example.extension.anime}")
//    private List<String> allowedExtensions;


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody @Valid DocumentRequest request) {
        // get the script sheet
        Sheet sheet = getByName(request.getName(), request.getLanguage(), request.getVersion());

        Collection<Image> results = new ArrayList<>();

        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getColumns().getImage().getOrdinal());
                byte[] payload = getPayload(ordinal,"image");

                Image image = imageService.add(ordinal,payload);
                results.add(image);
            }
        }

        Type targetType = new TypeToken<Collection<IdentifierResponse>>() {}.getType();

        Collection<IdentifierResponse> payload = modelMapper.map(results, targetType);


        for (IdentifierResponse item : payload) {
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/image/{sku}")
                    .buildAndExpand(item.getSku())
                    .toUriString();

            item.setUrl(url);
        }
         ApiResult<Collection<IdentifierResponse>> apiResult = ApiResult.<Collection<IdentifierResponse>>builder()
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