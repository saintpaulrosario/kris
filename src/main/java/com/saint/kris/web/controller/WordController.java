package com.saint.kris.web.controller;

import com.saint.kris.dao.WordDao;
import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.api.WordApi;
import com.saint.kris.web.request.ContentRequest;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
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
    @Transactional
    public ResponseEntity<ApiResult<WordDto>> add(@RequestBody @Valid WordRequest request) {
        List<TextRequest> textRequests = request.getTexts();
        List<ContentRequest> contentRequests = textRequests.getFirst().getContents();

        Integer textOrdinal = request.getTexts().getFirst().getOrdinal();

        Word word = wordService.getOrSave(request,textOrdinal);
        List<Text> texts  =  textService.save(textRequests,word);

        List<Content> contents = new ArrayList<>();
        for(Text text : texts) {
            var content = contentService.save(contentRequests,text,word);
            contents.addAll(content);
        }

        var result = wordService.update(word, texts,contents);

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

    @GetMapping("{sku}/identifier")
    public ResponseEntity<ApiResult<WordDto>> retrieveBySkuOrOrdinal(@PathVariable String sku) {

        var result = wordService.retrieveBySku(sku);

        if(result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        var payload = modelMapper.map(result, WordDto.class);
        var apiResult = ApiResult.<WordDto>builder();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult.payload(payload).build());
    }
}
