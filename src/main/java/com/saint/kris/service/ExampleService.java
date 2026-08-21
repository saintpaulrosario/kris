package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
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
public class ExampleService extends WordFacade<Example,ExampleDao> {
    private final ExampleRepository repository;
    private final BaseService services;
    @Override
    public Optional<ExampleDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<ExampleDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<Example> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Example> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Page<ExampleDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        return null;
    }

    @Override
    public Example add(Integer ordinal, Integer script, String payload) {
        Example example = fetchEntity(ordinal).orElseGet(()-> repository.save(Example.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTextService().add(example,script,payload);
        return example;
    }

    @Override
    public Example update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Example addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<ExampleDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Collection<ExampleDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<ExampleDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                0,
                200,
                Sort.by("createdDate").descending()
        );
        Page<ExampleDao> result = repository.findAllProjectedBySkuInAndTexts_Script_SkuIn(pageable,skus,scripts);

        return result;
    }

    @Override
    public Page<ExampleDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        Pageable pageable = PageRequest.of(
                0,
                200,
                Sort.by("createdDate").descending()
        );
        Page<ExampleDao> result = repository.findAllProjectedBySkuIn(pageable,skus);

        return result;
    }
}
