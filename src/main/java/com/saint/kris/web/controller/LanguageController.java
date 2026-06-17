package com.saint.kris.web.controller;

import com.saint.kris.entity.Language;
import com.saint.kris.entity.Word;
import com.saint.kris.service.*;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("language")
public class LanguageController extends BaseController {
    private final LanguageService languageService;

    public LanguageController(WordService wordService, TextService textService, ContentService contentService, ScriptService scriptService, LanguageService languageService) {
        super(wordService, textService, contentService, scriptService);
        this.languageService = languageService;
    }


    public ResponseEntity<ApiResult<Language>> add(@Valid @RequestBody WordRequest request){
        Word word = persist(request);
        Language language = languageService.save(request,word) ;

        return ResponseEntity.ok(ApiResult.<Language>builder().payload(language).build());
    }

    @PostMapping
    public ResponseEntity<ApiResult<List<Language>>> retrieveAll(WordRequest request){
        return null;
    }
}
