package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.codec.ServerSentEvent.builder;

@RestController
@RequestMapping("word")
@RequiredArgsConstructor
public class WordController implements WordApi {
    private final ModelMapper modelMapper;
    private final WordService wordService;
    private final TextService textService;
    private final ContentService contentService;

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<WordDto>> add(WordRequest request) {
        Word word = wordService.save(request);

        List<Text> texts = new ArrayList<>();

        for(TextRequest textRequest : request.getTexts()) {
           var text  =  textService.save(textRequest);
           var content = contentService.save(textRequest.getContent(),text);
           text = textService.update(text, content,word);
           texts.add(text);
        }

        var result = wordService.update(word, texts);

        WordDto payload = modelMapper.map(result, WordDto.class);

        ApiResult<WordDto> apiResult = ApiResult.<WordDto>builder()
                .success(true)
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<List<WordDao>>> retrieveAll() {
        List<WordDao> payload = wordService.retrieveAll();
        var apiResult = ApiResult.<List<WordDao>>builder().payload(payload).build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }

    @GetMapping("identifier")
    public ResponseEntity<ApiResult<WordDto>> retrieveBySkuOrOrdinal(@RequestParam(name = "sku",required = false)  String sku,
                                                                 @RequestParam(name = "ordinal",required = false) Integer ordinal) {
        if(!StringUtils.hasText(sku) && null == ordinal){
            throw new RuntimeException("sku or ordinal is required");
        }

        var result = wordService.retrieveBySkuOrOrdinal(sku,ordinal);
        if(result.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        var payload = modelMapper.map(result, WordDto.class);
        var apiResult = ApiResult.<WordDto>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }
}
