package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionContent;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.repository.DefinitionPayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DefinitionPayloadService extends PayloadFacade<DefinitionText, DefinitionContent, DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepository repository;

    @Override
    public DefinitionPayload add(DefinitionContent content, String value) {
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
    public DefinitionPayload update(DefinitionContent content, String text, Integer dialect) {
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
    public Collection<PayloadDao> fetchAll() {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByScripts(Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByLanguages(Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByDialects(Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<PayloadDao> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    @Override
    public Optional<DefinitionPayload> fetchByContentAndValue(Content content, String value) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionPayload> fetchByContent(Content content) {
        return repository.findByContent(content);
    }
}
