package com.saint.kris.web.controller;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.*;
import com.saint.kris.dto.WordContentDto;
import com.saint.kris.dto.WordDto;
import com.saint.kris.dto.WordPayloadDto;
import com.saint.kris.dto.WordTextDto;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("word")
@Slf4j
public class WordController extends WordApi<WordDto,WordTextDto, WordContentDto,WordPayloadDto,WordPayloadDto> {
    private final WordService wordService;
    private final WordPayloadService wordPayloadService;
    private final WordTextService wordTextService;
    private final WordContentService wordContentService;
    private final MediumFacade<Image, ImageDao> imageService;
    private final ModelMapper modelMapper;

    public WordController(NumericalConverter numericalConverter, ModelMapper modelMapper, WordService wordService, WordPayloadService wordPayloadService, WordTextService wordTextService, WordContentService wordContentService, MediumFacade<Image, ImageDao> imageService, ModelMapper modelMapper1) {
        super(numericalConverter, modelMapper);
        this.wordService = wordService;
        this.wordPayloadService = wordPayloadService;
        this.wordTextService = wordTextService;
        this.wordContentService = wordContentService;
        this.imageService = imageService;
        this.modelMapper = modelMapper1;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<WordDto>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Word> results = new ArrayList<>();
        for(WordModel model: models){
           Word word =  wordService.add(model.getOrdinal(), model.getScript(), model.getText());
           results.add(word);
        }

        Collection<WordDto> responses =  modelMapper.map(
                results,
                new TypeToken<Collection<WordDto>>() {}.getType()
        );


        for(WordDto response: responses){

            String uri = getWordUrl(response.getSku());
            response.setUrl(uri);

            response.getTexts().forEach(text->{
                text.setUrl(getTextUrl(text.getSku()));
            });
        }

        var apiResult =  ApiResult.<Collection<WordDto>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDto>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(name = "maya",required = false) Types maya
    ) {
        PagedModel<WordDao>  results = wordService.fetchAll(page,size);
        List<WordDao> daos = results.getContent();

        List<WordDto> dtos =  modelMapper.map(
                daos,
                new TypeToken<List<WordDto>>() {}.getType()
        );

        for(WordDto dto: dtos){
           String url =  getWordUrl(dto.getSku());
            dto.setUrl(url);

            dto.getTexts().forEach(text->{
                String textUrl = getTextUrl(text.getSku());
                text.setUrl(textUrl);
            });
        }



        Page<WordDto> pages = new PageImpl<>(dtos);
        PagedModel<WordDto> pagedModel = new PagedModel<>(pages);



        ApiResult<PagedModel<WordDto>> apiResult = ApiResult.<PagedModel<WordDto>>builder()
                .payload(pagedModel)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("{sku}")
    @Override
    public ResponseEntity<ApiResult<WordDto>> fetch(
            @PathVariable UUID sku
    ) {
        WordDao dao = wordService.fetch(sku).orElseThrow();
        WordDto dto = modelMapper.map(dao,WordDto.class);

        String uri = getWordUrl(dto.getSku());
        dto.setUrl(uri);

        dto.getTexts().forEach(text -> {
            text.setUrl(getTextUrl(text.getSku()));
        });

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("/text/{sku}")
    public ResponseEntity<ApiResult<WordTextDto>> fetchText(@PathVariable UUID sku){
        WordTextDao dao = wordTextService.fetch(sku).orElseThrow();
        WordTextDto dto = modelMapper.map(dao,WordTextDto.class);
        dto.setUrl(getTextUrl(dto.getSku()));

        String wordUrl = getWordUrl(dto.getWord().getSku());
        dto.getWord().setUrl(wordUrl);

        dto.getContents().forEach(content->{
            content.setUrl(getContentUrl(content.getSku()));
        });

        var apiResult = ApiResult.<WordTextDto>builder()
                .payload(dto)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }


    @GetMapping("/content/{sku}")
    public ResponseEntity<ApiResult<WordContentDto>> fetchContent(@PathVariable UUID sku) {

        WordContentDao dao = wordContentService.fetch(sku).orElseThrow();
        WordContentDto dto = modelMapper.map(dao, WordContentDto.class);
        dto.setUrl(getContentUrl(dto.getSku()));
        ApiResult<WordContentDto> apiResult = ApiResult.<WordContentDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping("/payload/{sku}")
    public ResponseEntity<ApiResult<WordPayloadDto>> fetchPayload(@PathVariable UUID sku) {

        WordPayloadDao dao = wordPayloadService.fetch(sku).orElseThrow();
        WordPayloadDto dto = modelMapper.map(dao, WordPayloadDto.class);
        dto.setUrl(getPayloadUrl(dto.getSku()));
        ApiResult<WordPayloadDto> apiResult = ApiResult.<WordPayloadDto>builder().payload(dto).build();

        return ResponseEntity.ok(apiResult);
    }

    @Override
    @PutMapping("image")
    public ResponseEntity<ApiResult<Collection<WordDto>>> addImage(@RequestBody DocumentRequest request) {
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());

        Collection<Word> results = new ArrayList<>();
        for(Row row: sheet){
            if(!isRowEmpty(row)){
                Integer ordinal = getNumeric(row,request.getSheet().getWord().getOrdinal());
                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage().getOrdinal());
                Integer imageRank = getNumeric(row,request.getSheet().getImage().getRank());

                //Word word =  wordService.add(ordinal,imageOrdinal,imageRank);
                results.add(null);
            }
        }

        Collection<List<WordDto>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<WordDto>>> apiResult = ApiResult.<Collection<List<WordDto>>>builder()
                .payload(payload)
                .build();

        return null;

        //return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
