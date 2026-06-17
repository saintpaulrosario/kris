package com.saint.kris.web.controller;

import com.saint.kris.entity.Language;
import com.saint.kris.service.*;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("language")
public class LanguageController extends BaseController {


    public LanguageController(WordService wordService, TextService textService, ContentService contentService, ScriptService scriptService, LanguageService languageService) {
        super(wordService, textService, contentService, scriptService, languageService);
    }

    @PostMapping
    public ResponseEntity<ApiResult<List<Language>>> retrieveAll(WordRequest request){
        return null;
    }
}
