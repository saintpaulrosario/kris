package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.Example;
import com.saint.kris.repository.DefinitionRepository;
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
public class DefinitionService extends  WordFacade<Definition, DefinitionDao> {
    private final DefinitionRepository repository;
    private final DefinitionTextService textService;
    private final BaseService services;


    @Override
    public Optional<DefinitionDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<DefinitionDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Definition> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Definition> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Page<DefinitionDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        Page<DefinitionDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }

    @Override
    public Definition add(Integer ordinal, Integer script, String payload) {
        Definition definition = fetchEntity(ordinal).orElseGet(()-> repository.save(Definition
                .builder()
                        .ordinal(ordinal)
                .build()));
         textService.add(definition,script,payload);
        return definition;
    }

    @Override
    public Definition update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Definition addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<DefinitionDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        Page<DefinitionDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Collection<DefinitionDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<DefinitionDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                0,
                200,
                Sort.by("createdDate").descending()
        );
        Page<DefinitionDao> result = repository.findAllProjectedBySkuInAndTexts_Script_SkuIn(pageable,skus,scripts);

        return result;
    }

    @Override
    public Page<DefinitionDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        Pageable pageable = PageRequest.of(
                0,
                200,
                Sort.by("createdDate").descending()
        );
        Page<DefinitionDao> result = repository.findAllProjectedBySkuIn(pageable,skus);

        return result;
    }

    public Definition addExample(Integer definitionOrdinal, Integer exampleOrdinal) {
        Definition entity = fetchEntity(definitionOrdinal).orElseThrow();
        Example exampleEntity = services.getExampleService().fetchEntity(exampleOrdinal).orElseThrow();

        if(entity.getExamples().contains(exampleEntity)){
            entity.getExamples().add(exampleEntity);
            entity = repository.save(entity);
        }
        return entity;
    }
}
