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
public class TranslationContentService extends ContentFacade<TranslationText, TranslationContent, TranslationContentDao> {
    private final WordContentRepository repository;
    private final TranslationPayloadService translationPayloadService;
    private final LanguageService languageService;
    private final DialectService dialectService;
    private final BaseService services;

    @Override
    public TranslationContent add(TranslationText text, String payload) {

        TranslationContent content = fetchByText(text)
                .orElseGet(()-> repository.save(TranslationContent.builder()
                                .ordinal(text.getOrdinal())
                                .text(text)
                        .build()));
        translationPayloadService.add(content,payload);
        return content;
    }




    @Override
    public TranslationContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        Translation translation = services.getTranslationService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        TranslationText translationText = services.getTranslationTextService()
                .fetchByWordAndScript(translation,scriptEntity).orElseThrow();

        TranslationContent content = fetchByText(translationText).orElseThrow();
        Language languageEntity = languageService.fetchEntity(language).orElseThrow();
        if(!content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }
        translationPayloadService.update(content,  text, dialect);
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

    @Override
    public Optional<TranslationContent> fetchOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndText_ScriptOrdinal(ordinal,script);
    }

    @Override
    public Collection<TranslationContentDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<TranslationContentDao> fetch(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationContentDao> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TranslationContentDao> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationContentDao> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationContentDao> fetchAll() {
        return List.of();
    }

    @Override
    public Optional<TranslationContent> fetchByText(TranslationText text) {
        return repository.findByText(text);
    }

}
