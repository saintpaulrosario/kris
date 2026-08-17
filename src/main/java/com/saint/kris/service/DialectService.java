package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DialectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class DialectService extends WordFacade<Dialect, DialectDao> {
    private final DialectRepository repository;
    private final BaseService services;

    @Override
    public Dialect add(Integer ordinal, Integer script, Integer language, Integer dialect, String payload) {
        Dialect entity =  fetchEntity(ordinal).orElseGet(()-> repository.save(Dialect.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(entity,script,language,dialect, payload);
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
