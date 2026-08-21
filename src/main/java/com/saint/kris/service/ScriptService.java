package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.ScriptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService extends WordFacade<Script, ScriptDao> {
    private final ScriptRepository repository;
    private final BaseService services;


    @Transactional
    @Override
    public Script add(Integer ordinal, Integer script, String payload) {
        try {
            Script entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Script.builder()
                            .ordinal(ordinal)
                    .build()));
            services.getTranslationTextService().add(entity,script,payload);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Script update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Script addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<ScriptDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);
    }

    @Override
    public Collection<ScriptDao> fetch(List<UUID> identifiers) {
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
    public Optional<ScriptDao> fetch(Integer ordinal) {
       return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<ScriptDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Script> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Script> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Page<ScriptDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<ScriptDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }


}
