package com.saint.kris.web.controller;

import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.service.ContentService;
import com.saint.kris.service.TextService;
import com.saint.kris.service.WordService;
import com.saint.kris.web.request.ContentRequest;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Getter
public abstract class BaseController {
    private final WordService wordService;
    private final TextService textService;
    private final ContentService contentService;

    public Word persist(WordRequest request){
        List<TextRequest> textRequests = request.getTexts();

        Integer textOrdinal = request.getTexts().getFirst().getOrdinal();

        Word word = wordService.getOrSave(request,textOrdinal);

        List<Text> texts = new ArrayList<>();
        List<Content> contents = new ArrayList<>();
        for(TextRequest textRequest : textRequests) {
            Text text  =  textService.save(textRequest,word);
            texts.add(text);

            for(ContentRequest contentRequest : textRequest.getContents()){
                var content = contentService.save(contentRequest,text,word);
                contents.add(content);
            }
        }

        var result = wordService.update(word, texts,contents);
        return result;
    }
}
