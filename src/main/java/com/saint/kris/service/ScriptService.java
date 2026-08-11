package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Identifier;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.ScriptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        Script entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Script.builder()
                        .ordinal(script)
                .build()));
        services.getTranslationTextService().add(entity,script,payload);
        return entity;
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
    public Page<ScriptDao> getAllProjectedBy(Pageable pageable) {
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
    public Page<ScriptDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<ScriptDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

}
