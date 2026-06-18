package com.saint.kris.web.controller;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.service.*;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("language")
public class LanguageController extends BaseController {


    public LanguageController(WordService wordService, TextService textService,
                              ContentService contentService, ScriptService scriptService,
                              TypeService typeService,
                              LanguageService languageService) {
        super(wordService, textService, contentService, scriptService, languageService,typeService);
    }

    @GetMapping
    public ResponseEntity<ApiResult<List<LanguageDao>>> retrieveAll(WordRequest request){
        var payload = getLanguageService().retrieveAll();
        var apiResult = ApiResult.<List<LanguageDao>>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }
}
