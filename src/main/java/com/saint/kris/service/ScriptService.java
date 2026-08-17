package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.ScriptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public Script add(Integer ordinal, Integer script, Integer language, Integer dialect, String payload) {
        try {
            Script entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Script.builder()
                            .ordinal(ordinal)
                    .build()));
            services.getTranslationTextService().add(entity,script,null,null,payload);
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
