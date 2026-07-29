package com.saint.kris.web.controller;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Identifier;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.*;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import com.saint.kris.web.response.WordResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.*;

@RestController
@RequestMapping("word")
@Slf4j
public class WordController extends WordApi<Word,WordDao> {
    private final WordFacade<Word,WordDao> wordService;
    private final MediumFacade<Image, ImageDao> imageService;
    private final ModelMapper modelMapper;

    public WordController(NumericalConverter numericalConverter, WordFacade<Word, WordDao> wordService, MediumFacade<Image, ImageDao> imageService, ModelMapper modelMapper) {
        super(numericalConverter);
        this.wordService = wordService;
        this.imageService = imageService;
        this.modelMapper = modelMapper;
    }


    @PostMapping
    @Override
    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody DocumentRequest request) {
        Collection<WordModel> models = getModels(request);
        Collection<Word> results = new ArrayList<>();
        for(WordModel model: models){
           Word word =  wordService.add(model.getOrdinal(), model.getScript(), model.getText());
           results.add(word);
        }

        Collection<IdentifierResponse> responses =  modelMapper.map(
                results,
                new TypeToken<Collection<IdentifierResponse>>() {}.getType()
        );


        for(IdentifierResponse response: responses){

            String uri = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{sku}")
                    .buildAndExpand(response.getSku())
                    .toUriString();
//            String uri = ServletUriComponentsBuilder
//                    .fromCurrentContextPath()
//                    .path("/api/words")
//                    .path(response.getSku().toString())
//                    .toUriString();
        }

        var apiResult =  ApiResult.<Collection<IdentifierResponse>>builder()
                .success(true)
                .payload(responses)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


    @GetMapping
    @Override
    public ResponseEntity<ApiResult<PagedModel<WordDao>>> fetchAll(
            @RequestParam(defaultValue = "0",name = "page") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(name = "maya",required = false) Types maya
    ) {
        PagedModel<WordDao>  payloads = wordService.fetchAll(page,size);


        ApiResult<PagedModel<WordDao>> apiResult = ApiResult.<PagedModel<WordDao>>builder()
                .payload(payloads)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(apiResult);

    }

    @GetMapping("{identifier}")
    @Override
    public ResponseEntity<ApiResult<WordDao>> fetch(
            @PathVariable UUID identifier
    ) {
        WordDao payload = wordService.fetch(identifier).orElseThrow();

//        WordEvent wordEvent = WordEvent.builder()
//                .type(WordEventType.WORD_FETCHED)
//                .payload(List.of(payload))
//                .build();

        //eventPublisher.publishEvent(wordEvent);
        var apiResult = ApiResult.<WordDao>builder()
                .payload(payload)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @Override
    @PutMapping("image")
    public ResponseEntity<ApiResult<Collection<WordDao>>> addImage(@RequestBody DocumentRequest request) {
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

        Collection<List<WordDao>> payload = modelMapper.map(results, Collection.class);

        ApiResult<Collection<List<WordDao>>> apiResult = ApiResult.<Collection<List<WordDao>>>builder()
                .payload(payload)
                .build();

        return null;

        //return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }


}
