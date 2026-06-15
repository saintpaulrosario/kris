package com.saint.kris.web.controller;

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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
           text = textService.update(text, content);
           texts.add(text);
        }

        word.setTexts(texts);

        var result = wordService.update(word);

        WordDto payload = modelMapper.map(result, WordDto.class);


        ApiResult<WordDto> apiResult = ApiResult.<WordDto>builder()
                .success(true)
                .payload(payload)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }
}
