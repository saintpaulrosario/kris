package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TextService extends TextFacade<Word,Text,TextDao> {
   private final TextRepositoryFacade<Text,TextDao> repository;
   private final ContentFacade<Word,Content,ContentDao> contentService;


    /***
     * add a text for a word
     * @param word persisted {@link Word}
     * @param script persisted {@link Script}
     * @param payload of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Transactional
    @Override
    public Text add(Word word, Script script, String payload) {
        Text text = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal()).orElse(Text.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(script)
                .build());

        contentService.add(word,script,text,payload);
        return text;
    }

    @Override
    public Optional<TextDao> fetch(Integer ordinal){
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Collection<TextDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<TextDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Text> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Text> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<Text> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }
}
