package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.repository.DefinitionPayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DefinitionPayloadService extends PayloadFacade<DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepository repository;

    @Override
    public DefinitionPayload add(Content content, String value) {
        DefinitionPayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(DefinitionPayload.builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));

        return payload;
    }

    @Override
    public Optional<DefinitionPayload> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionPayload> fetchEntity(Integer ordinal) {
        return List.of();
    }

    @Override
    public Optional<DefinitionPayloadDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetch(Integer ordinal) {
        return List.of();
    }

    @Override
    public DefinitionPayload update(Content content, String text, Integer dialect) {
        return null;
    }

    @Override
    public DefinitionPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
        return null;
    }

    @Override
    public Collection<IdentifierDao> fetchAll(Example<DefinitionPayload> of) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetch(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAll() {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByScripts(Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByLanguages(Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByDialects(Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionPayloadDao> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Optional<DefinitionPayload> fetchByContentAndValue(Content content, String value) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionPayload> fetchByContent(Content content) {
        return List.of();
    }

}
