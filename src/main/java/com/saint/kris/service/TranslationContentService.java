package com.saint.kris.service;

import com.saint.kris.dao.TranslationContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TranslationContentService extends ContentFacade<Translation, TranslationText, TranslationContent, TranslationContentDao> {
    private final WordContentRepository repository;
    private final TranslationPayloadService translationPayloadService;
    private final LanguageService languageService;

    @Override
    public TranslationContent add(TranslationText text, String payload) {
       TranslationContent content = fetchByText(text)
               .orElseGet(()-> repository.save(TranslationContent.builder()
                               .ordinal(text.getOrdinal())
                               .text(text)
                       .build()));

       TranslationPayload translationPayload =  translationPayloadService.add(content,payload);
       content.getPayloads().add(translationPayload);
       return content;
    }

    private Optional<TranslationContent> fetchByText(TranslationText text) {
        return repository.findByText(text);
    }

    @Override
    public TranslationContent update(TranslationText text, Integer rank, Integer language, Integer dialect) {
        TranslationContent content = fetchByText(text).orElseThrow();
        Language languageEntity = languageService.fetchEntity(language).orElseGet(()-> languageService.add(language,language,null));
        if(content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }
        translationPayloadService.update(content,rank,dialect);
        return content;
    }

    @Override
    public Optional<TranslationContent> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<TranslationContent> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationContentDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<TranslationContentDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Page<TranslationContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

}
