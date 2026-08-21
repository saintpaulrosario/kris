package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DialectRepository;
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
public class DialectService extends WordFacade<Dialect, DialectDao> {
    private final DialectRepository repository;
    private final BaseService services;

    @Override
    public Dialect add(Integer ordinal, Integer script,String payload) {
        Dialect entity =  fetchEntity(ordinal).orElseGet(()-> repository.save(Dialect.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(entity,script, payload);
        return entity;
    }

    @Override
    public Dialect update(Integer dialect, Integer language) {
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        dialectEntity.getLanguages().add(languageEntity);
        return repository.save(dialectEntity);
    }

    @Override
    public Dialect addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<DialectDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);
    }

    @Override
    public Collection<DialectDao> fetch(List<UUID> identifiers) {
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

    @Override
    public Optional<DialectDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<DialectDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Dialect> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Dialect> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Page<DialectDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<DialectDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }

}
