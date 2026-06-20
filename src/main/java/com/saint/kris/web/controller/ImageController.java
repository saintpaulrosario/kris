package com.saint.kris.web.controller;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.exception.AppException;
import com.saint.kris.exception.ImageNotFoundException;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.service.ImageService;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.ImageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartRequest;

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

    @PostMapping(consumes = {
        MediaType.IMAGE_PNG_VALUE,
                MediaType.IMAGE_JPEG_VALUE,
                MediaType.APPLICATION_OCTET_STREAM_VALUE,
            MediaType.MULTIPART_FORM_DATA_VALUE
    })
    public ResponseEntity<ApiResult<ImageResponse>> add(@RequestBody List<MultipartFile> files,
                                                        @RequestParam(value = "image",required = false) Integer image,
                                                        @RequestParam(value = "words",required = false) List<Integer> words,
                                                        @RequestParam(value = "sounds",required = false) List<Integer> sounds
    ) {
        try {
            var file = files.getFirst();
            var data = file.getBytes();

            var request = MediaRequest.builder()
                    .size(file.getSize())
                    .fileName(file.getOriginalFilename())
                    .ordinal(image)
                    .words(words)
                    .sounds(sounds)
                    .payload(data)
                    .build();

            var result = imageService.add(request);

            var payload = modelMapper.map(result , ImageResponse.class);
            String encoding = Base64.getEncoder().encodeToString(result.getPayload());
            payload.setPayload(encoding);

            ApiResult<ImageResponse> apiResult = ApiResult.<ImageResponse>builder()
                    .success(true)
                    .payload(payload)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
        }catch (Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }

    @GetMapping("{sku}/sku")
    public ResponseEntity<ApiResult<ImageResponse>> fetchBySku(
            @PathVariable String sku) {


        //  todo not throw exception using handler.. create custom exceptions class
        var result = imageService.findBySku(sku).orElse(null);

        if(ObjectUtils.isEmpty(result)){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        var payload = modelMapper.map(result, ImageResponse.class);
        String encoding = Base64.getEncoder().encodeToString(result.getPayload());
        payload.setPayload(encoding);

        ApiResult<ImageResponse> apiResult = ApiResult.<ImageResponse>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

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

        for(ImageDao image : results) {
            var response = modelMapper.map(image, ImageResponse.class);
            String encodedImage =  Base64.getEncoder().encodeToString(image.getPayload());
            response.setPayload(encodedImage);

            payload.add(response);
        }

        ApiResult<List<ImageResponse>> apiResult = ApiResult.<List<ImageResponse>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}