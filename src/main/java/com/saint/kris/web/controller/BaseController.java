package com.saint.kris.web.controller;

import com.saint.kris.entity.Text;
import com.saint.kris.entity.Type;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.service.*;
import com.saint.kris.web.request.ContentRequest;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Getter
public abstract class BaseController {
    private final WordService wordService;
    private final TextService textService;
    private final ContentService contentService;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final TypeService typeService;

    @Transactional
    public Word persist(WordRequest request){
        Word word = null;
        for(TextRequest textRequest : request.getTexts()) {
            for(ContentRequest contentRequest : textRequest.getContents()){
                for(Types type: textRequest.getTypes()){
                     word = getOrSave(textRequest,type);
                    Text text  =  textService.save(textRequest,word);
                     contentService.save(contentRequest,text,word);
                }
            }
        }
        return word;
    }

    @Transactional
    public Word getOrSave(TextRequest request,Types type){
        Word word = null;
        switch (type){
            case SCRIPT:
                word = scriptService.getOrSave(request);
                break;
            case LANGUAGE:
                var script = scriptService
                        .retrieveEntityByOrdinal(request.getScript())
                        .orElseThrow(() -> new RuntimeException("Script not found"));

                word = languageService.getOrSave(request,script);
            case TYPE:
                word = typeService.getOrSave(request);
                break;

            default:
                break;
        }

        return word;
    }
}
