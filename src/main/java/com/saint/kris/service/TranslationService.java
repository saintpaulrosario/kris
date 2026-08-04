package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class TranslationService extends WordFacade<Translation, TranslationDao> {
    private final TranslationRepository repository;
    private final BaseService services;


    @Override
    public Translation add(Integer ordinal, Integer script, String payload) {
        Translation entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Translation.builder()
                .ordinal(ordinal).build()));

        services.getTranslationTextService().add(entity,script,payload);
        return entity;
    }

    @Override
    public Translation update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Optional<TranslationDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"TRANSLATION");
    }

    @Override
    public Optional<TranslationDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"TRANSLATION");
    }


    @Override
    public Optional<Translation> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"TRANSLATION");
    }

    @Override
    public Optional<Translation> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"TRANSLATION");
    }

    @Override
    public Page<TranslationDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<TranslationDao> result = repository.findAllProjectedByType(pageable,"TRANSLATION");
        return result;
    }

}
