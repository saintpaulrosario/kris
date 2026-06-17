package com.saint.kris.web.controller;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.ScriptService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("script")
@Slf4j
public class ScriptController extends BaseController {
    private final ScriptService scriptService;

    public ScriptController(WordService wordService, TextService textService, ContentService contentService, ScriptService scriptService, ScriptService scriptService1) {
        super(wordService, textService, contentService, scriptService);
        this.scriptService = scriptService1;
    }

//    @PostMapping
//    public ResponseEntity<ApiResult<Script>> add (@RequestBody @Valid WordRequest request){
//        Word word = persist(request);
//        //use row and ordinal for script
//
//        Script script = scriptService.add(word);
//
//        ApiResult<Script> apiResult = ApiResult.<Script>builder().payload(script).build();
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//    }

    @GetMapping
    public ResponseEntity<ApiResult<List<ScriptDao>>> retrieveAll(){
        List<ScriptDao> scripts = scriptService.retrieveAll();
        ApiResult<List<ScriptDao>> apiResult = ApiResult.<List<ScriptDao>>builder().payload(scripts).build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
    }
}
