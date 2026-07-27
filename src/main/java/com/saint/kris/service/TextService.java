package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TextRepository;
import lombok.Getter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Getter
public class TextService extends TextFacade<Text,TextDao> {
   private final TextRepository repository;


    public TextService(BaseService services,TextRepository repository) {
        super(services);
        this.repository = repository;
    }


    /***
     * add a text for a word
     * @param word persisted {@link Word}
     * @param script persisted {@link Word}
     * @param text of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Transactional
    @Override
    public Text add(Word word, Word script, String text) {

       Text textEntity = fetchByOrdinalAndScript(word.getOrdinal(), script.getOrdinal()).orElseGet(()-> repository.save(Text.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(script)
                .build()));
        getServices().getContentService().add(word,script,textEntity,text);
        //getServices().getPayloadService().add(word,script,textEntity,text);
        return textEntity;
    }

    @Override
    public Optional<TextDao> fetch(Integer ordinal){
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Collection<TextDao> fetchAll() {
        return repository.findAllProjectedByType("WORD");
    }

    @Override
    public Optional<Text> fetchEntityAndText(Integer ordinal, String text) {
        //return repository.findByOrdinalTextAndType(ordinal,text);
        return null;
    }

    @Override
    public Page<TextDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByType(pageable,"WORD");
    }

    @Override
    public Optional<Text> fetchByOrdinalTextAndScript(Integer ordinal, String text,Integer script) {
        return null;
    }

    @Override
    public Optional<TextDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Text> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<Text> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Text> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }
}
