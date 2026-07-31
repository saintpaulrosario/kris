package com.saint.kris.service;

import com.saint.kris.dao.WordContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordContentRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class WordContentService extends ContentFacade<Word, WordText, WordContent, WordContentDao> {
    private final WordContentRepository repository;
    private final WordPayloadService wordPayloadService;
    private final LanguageService languageService;

    @Override
    public WordContent add(WordText text, String payload) {
       WordContent content = fetchByText(text)
               .orElseGet(()-> repository.save(WordContent.builder()
                               .ordinal(text.getOrdinal())
                               .text(text)
                       .build()));

       WordPayload wordPayload =  wordPayloadService.add(content,payload);
       content.getPayloads().add(wordPayload);
       return content;
    }

    private Optional<WordContent> fetchByText(WordText text) {
        return repository.findByText(text);
    }

    @Override
    public WordContent update(WordText text, Integer rank, Integer language, Integer dialect) {
        WordContent content = fetchByText(text).orElseThrow();
        Language languageEntity = languageService.fetchEntity(language).orElseGet(()-> languageService.add(language,language,null));
        if(content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }
        wordPayloadService.update(content,rank,dialect);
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

}
