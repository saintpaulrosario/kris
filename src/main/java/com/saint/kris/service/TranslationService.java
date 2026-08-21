package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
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
    private final ModelMapper modelMapper;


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
    public Translation addImage(Integer ordinal, Integer imageOrdinal) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Image image = services.getImageService().fetchEntity(imageOrdinal).orElseThrow();

        if(!translation.getImages().contains(image)){
            translation.getImages().add(image);
            translation = repository.save(translation);
        }

        return translation;
    }

    @Override
    public Page<TranslationDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<TranslationDao> result =  repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Collection<TranslationDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<TranslationDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {
        return null;
    }

    @Override
    public Page<TranslationDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        return null;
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
    public Page<TranslationDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<TranslationDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }

}
