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
public class TranslationTextService extends TextFacade<Translation, TranslationText, TranslationTextDao> {
   private final WordTextRepository repository;
   private final TranslationContentService contentService;


    /***
     * add a text for a word
     * @param word persisted {@link Translation}
     * @param script persisted {@link Script}
     * @param payload of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Transactional
    @Override
    public TranslationText add(Translation word, Script script, String payload) {
        TranslationText text = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal()).orElseGet(()-> repository.save(TranslationText.builder()
                .ordinal(word.getOrdinal())
                        .translation(word)
                        .script(script)
                .build()));

       TranslationContent content =  contentService.add(text,payload);
       text.getContents().add(content);
        return text;
    }

    @Override
    public Optional<TranslationTextDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationTextDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<TranslationText> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationText> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<TranslationText> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }

    @Override
    public Collection<TranslationTextDao> fetchAll() {
        return List.of();
    }

}
