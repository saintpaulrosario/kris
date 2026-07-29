package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LanguageService extends WordFacade<Language, LanguageDao>{
    private final LanguageRepository repository;
    private final WordFacade<Script, ScriptDao> scriptService;
    private final TextFacade<Word, Text, TextDao> textService;

    @Override
    public Language add(Integer ordinal, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();
        Language entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Language.builder()
                        .ordinal(ordinal)
                .build()));
        textService.add(entity,scriptEntity,payload);
        return entity;
    }

    @Override
    public Optional<LanguageDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<LanguageDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }


    @Override
    public Optional<Language> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Language> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public PagedModel<LanguageDao> fetchAll(Integer page, Integer size) {
        return null;
    }

}
