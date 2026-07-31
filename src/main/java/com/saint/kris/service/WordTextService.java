package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordTextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class WordTextService extends TextFacade<Word,WordText,WordTextDao> {
   private final WordTextRepository repository;
   private final WordContentService contentService;


    /***
     * add a text for a word
     * @param word persisted {@link Word}
     * @param script persisted {@link Script}
     * @param payload of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Transactional
    @Override
    public WordText add(Word word, Script script, String payload) {
        WordText text = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal()).orElseGet(()-> repository.save(WordText.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(script)
                .build()));

       WordContent content =  contentService.add(text,payload);
       text.getContents().add(content);
        return text;
    }

    @Override
    public Optional<WordTextDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<WordTextDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<WordText> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<WordText> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<WordText> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }

    @Override
    public Collection<WordTextDao> fetchAll() {
        return List.of();
    }

}
