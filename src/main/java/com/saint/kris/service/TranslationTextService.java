package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordTextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TranslationTextService extends TextFacade<Word,TranslationText, TranslationTextDao> {
   private final WordTextRepository repository;
   private final TranslationContentService contentService;
   private final ScriptService scriptService;


    /***
     * add a text for a word
     * @param word persisted {@link Translation}
     * @param script persisted {@link Script}
     * @param payload of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Override
    public TranslationText add(Word word, Integer script,String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        TranslationText text = fetchByOrdinalAndScript(word.getOrdinal(),script).orElseGet(()-> repository.save(TranslationText.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(scriptEntity)
                .build()));

        contentService.add(text,payload);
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
    public Optional<TranslationText> fetchByWordAndScript(Word word, Integer script) {
        return repository.findByWordAndScript_ordinal(word,script);
    }

    @Override
    public Collection<TranslationTextDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Collection<IdentifierDao> findAllProjectedBy(Example<TranslationText> example) {
        return List.of();
    }

    @Override
    public Collection<TranslationTextDao> fetchAllByWordAndScripts(UUID sku, List<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TranslationTextDao> fetch(Collection<UUID> skus, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TextDao> fetch(Collection<UUID> skus) {
        return List.of();
    }

    public Optional<TranslationText> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }
}
