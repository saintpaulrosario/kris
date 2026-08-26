package com.saint.kris.web.controller;

import com.saint.kris.dao.*;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Translation;
import com.saint.kris.entity.Word;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.TranslationService;
import com.saint.kris.service.TranslationTextService;
import com.saint.kris.service.facade.TextServiceFacade;
import com.saint.kris.service.facade.WordServiceFacade;
import com.saint.kris.web.request.DocumentRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Component
public class WordControllerFacade<
        W extends Word,
        WD extends  WordDao,
        T extends Text,
        TD extends TextDao,
        C extends ContentDao,
        P extends PayloadDao
        ,S extends TraitDao> {
    private final WordServiceFacade<W,WD> wordService;
    private final TextServiceFacade<T, TD> textService;


    public WordControllerFacade(WordServiceFacade<W, WD> wordService,
                                TextServiceFacade<T, TD> textService) {
        this.wordService = wordService;
        this.textService = textService;
    }


    public Page<WD> fetchAll(Integer page, Integer size, Collection<String> skus,
                      Collection<String> scripts){

        size = size < 1? 50: size;

        Page<WD> results;
        if(!CollectionUtils.isEmpty(scripts)){
            List<UUID> ids = scripts.stream().map(UUID::fromString).toList();
            results = wordService.fetchAllByScript(page,size,ids);
        }else{
            results = wordService.fetchAll(page,size);
        }

        return results;
    }

    public Collection<W> add(Collection<WordModel> models){
        Collection<W> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            W entity =  wordService.add(word.getRow(), word.getOrdinal(), word.getScript(), word.getText());
            results.add(entity);
        }
        return results;
    }
}
