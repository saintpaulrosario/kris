package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LanguageService extends WordFacade<Language, LanguageDao>{
    private final LanguageRepository repository;
    private final BaseService services;


    @Override
    public Language add(Integer ordinal, Integer script, String payload) {
        Language entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Language.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(entity,script, payload);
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
    public Page<LanguageDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<LanguageDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }

    public Language update(Integer language, Integer script) {
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        languageEntity.getScripts().add(scriptEntity);
        return repository.save(languageEntity);
    }

    @Override
    public Language addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<LanguageDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);
    }

    @Override
    public Collection<LanguageDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<DefinitionDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {
        return null;
    }

    @Override
    public Page<DefinitionDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        return null;
    }

}
