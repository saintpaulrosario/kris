package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.WordContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.WordContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class WordContentService extends ContentFacade<Word, WordText, WordContent, WordContentDao> {
    private final WordContentRepository repository;
    private final BaseService services;


    @Override
    public Optional<WordContent> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return Optional.empty();
    }


    @Override
    public WordContent add(Word word,Script script, WordText text, String payload) {
       WordContent content = fetchByOrdinalScript(word.getOrdinal(),script.getOrdinal())
               .orElseGet(()-> repository.save(WordContent.builder()
                               .ordinal(word.getOrdinal())
                               .word(word)
                               .script(script)
                               .text(text)
                       .build()));

        services.getWordPayloadService().add(word,script,text,content,payload);
       return content;
    }

    @Override
    public WordContent add(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
        WordContent content = fetchByOrdinalScript(ordinal,script).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        content.getLanguages().add(languageEntity);
        content = repository.save(content);
        services.getWordPayloadService().add(content,rank,scriptEntity,languageEntity,dialect);
        return content;
    }

    @Override
    public Optional<WordContent> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<WordContent> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<WordContentDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<WordContentDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Page<WordContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<WordContent> fetchByOrdinalScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalScript(ordinal,script);
    }
}
