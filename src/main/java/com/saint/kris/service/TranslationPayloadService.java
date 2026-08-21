package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationPayloadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TranslationPayloadService extends PayloadFacade<TranslationPayload, TranslationPayloadDao> {
    private final TranslationPayloadRepository repository;
    private final TranslationTraitService traitService;
    private final BaseService services;


    @Override
    public TranslationPayload add(Content content, String value) {

        TranslationPayload payload = fetchByContentAndValue(content,value).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .content(content)
                        .value(value)
                .build());
        traitService.add(payload);
        payload = repository.save(payload);
        return payload;
    }

    @Override
    public TranslationPayload update(
            Content content,
            String text,
            Integer dialect) {

        TranslationPayload payload = fetchByContentAndValue(content,text).orElseThrow();
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        if (!payload.getDialects().contains(dialectEntity)) {
            payload.getDialects().add(dialectEntity);
            payload = repository.save(payload);
        }
        traitService.add(payload);
        return payload;
    }

    private Optional<TranslationPayload> fetchByContentAndValue(TranslationContent content, String value) {
        return repository.findByContentAndValue(content,value);
    }



    private Collection<TranslationPayload> fetchByContent(TranslationContent content) {
        return  repository.findByContent(content);
    }


    @Override
    public TranslationPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        TranslationPayload entity = fetchByOrdinalAndDialect(ordinal,dialectEntity).orElseThrow();
        Sound soundEntity =  services.getSoundService().fetchEntity(sound).orElseThrow();
        if(!entity.getSounds().contains(soundEntity)){
            entity.getSounds().add(soundEntity);
            entity = repository.save(entity);
        }

        return entity;
    }

    @Override
    public Collection<IdentifierDao> fetchAll(Example<TranslationPayload> of) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetch(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAll() {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByScripts(Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByLanguages(Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByDialects(Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<TranslationPayloadDao> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }


    @Override
    public Optional<TranslationPayload> fetchByContentAndValue(Content content, String value) {
        return Optional.empty();
    }

    @Override
    public Collection<TranslationPayload> fetchByContent(Content content) {
        return List.of();
    }


    private Optional<TranslationPayload> fetchByOrdinalAndDialect(Integer ordinal, Dialect dialect) {
        return repository.findByOrdinalAndDialectsIn(ordinal, Collections.singletonList(dialect));
    }


    @Override
    public Optional<TranslationPayload> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Collection<TranslationPayload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationPayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<TranslationPayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

}
