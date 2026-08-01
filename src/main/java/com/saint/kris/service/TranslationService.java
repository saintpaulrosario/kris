package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TranslationService extends WordFacade<Translation, TranslationDao> {
    private final WordRepository repository;
    private final TranslationTextService translationTextService;
    private final ScriptService scriptService;

    @Override
    public Translation add(Integer ordinal, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script)
                .orElseGet(()-> scriptService.add(script,script,payload));
        Translation entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Translation.builder()
                .ordinal(ordinal).build()));

        TranslationText text  = translationTextService.add(entity,scriptEntity,payload);
        entity.getTexts().add(text);
        return entity;
    }

    @Override
    public Optional<TranslationDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }


    @Override
    public Optional<Translation> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Translation> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public PagedModel<TranslationDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<TranslationDao> result = repository.findAllProjectedBy(pageable);
        return new PagedModel<>(result);
    }

}
