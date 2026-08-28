package com.saint.kris.web.controller;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.service.facade.*;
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
        C extends Content,
        CD extends ContentDao,
        P extends Payload,
        PD extends  PayloadDao,
        S extends Trait,SD extends TraitDao> {
    private final WordServiceFacade<W,WD> wordService;
    private final TextServiceFacade<T, TD> textService;
    private final ContentServiceFacade<C,CD> contentService;
    private final PayloadServiceFacade<P,PD> payloadService;
    private final TraitServiceFacade<S,SD> traitService;

    public WordControllerFacade(WordServiceFacade<W, WD> wordService,
                                TextServiceFacade<T, TD> textService, ContentServiceFacade<C, CD> contentService, PayloadServiceFacade<P, PD> payloadService, TraitServiceFacade<S, SD> traitService) {
        this.wordService = wordService;
        this.textService = textService;
        this.contentService = contentService;
        this.payloadService = payloadService;
        this.traitService = traitService;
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

    public Collection<C> addContents(Collection<WordModel> models) {
        Collection<C> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata reference = model.getReference();
            WordMetadata word = model.getWord();
            C content =  contentService.update(
                    reference.getRow(),
                    word.getOrdinal(),
                    word.getText(),
                    word.getScript(), reference.getLanguage(),reference.getDialect());
            results.add(content);
        }
        return results;
    }

    public Collection<W> addType(Collection<WordModel> models) {
        Collection<W> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata reference = model.getReference();
            WordMetadata word = model.getWord();
            W entity =  wordService.addType(
                    word.getOrdinal(),
                    reference.getOrdinal());
            results.add(entity);
        }
        return results;
    }


    public Collection<W> addExample(Collection<WordModel> models) {
        Collection<W> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            WordMetadata reference = model.getReference();
            W result = wordService.example(word.getOrdinal(), reference.getOrdinal());
            results.add(result);
        }
        return results;
    }

    public Collection<W> addDefinition(Collection<WordModel> models) {
        Collection<W> results = new ArrayList<>();
        for(WordModel model: models){
            WordMetadata word = model.getWord();
            WordMetadata reference = model.getReference();
            W translation = wordService.definition(word.getOrdinal(),
                    reference.getDefinition());
            results.add(translation);
        }
        return results;
    }
}
