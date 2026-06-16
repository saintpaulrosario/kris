package com.saint.kris.web.controller;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.ScriptService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.request.ContentRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("script")
@RequiredArgsConstructor
@Slf4j
public class ScriptController {
    private final ScriptService scriptService;
    private final WordService wordService;
    private final TextService textService;
    private final ContentService contentService;

    @PostMapping
    public ResponseEntity<ApiResult<Script>> add (@RequestBody @Valid WordRequest request){
        var textRequests = request.getTexts();
        List<ContentRequest> contentRequests = textRequests.getFirst().getContents();

        int textOrdinal = request.getTexts().getFirst().getOrdinal();

        Word word = wordService.getOrSave(request,textOrdinal);
        List<Text> texts = textService.save(textRequests,word);

        List<Content> contents = new ArrayList<>();

        for(Text txt : texts) {
            var content = contentService.save(contentRequests,txt,word);
            contents.addAll(content);
        }

        Script script = scriptService.add(texts,textOrdinal);

        ApiResult<Script> apiResult = ApiResult.<Script>builder().payload(script).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<List<ScriptDao>>> retrieveAll(){
        List<ScriptDao> scripts = scriptService.retrieveAll();
        ApiResult<List<ScriptDao>> apiResult = ApiResult.<List<ScriptDao>>builder().payload(scripts).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }
}
