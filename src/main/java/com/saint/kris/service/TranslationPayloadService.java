package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationPayloadRepository;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TranslationPayloadService extends PayloadFacade<TranslationText,TranslationContent, TranslationPayload, TranslationPayloadDao> {
    private final TranslationPayloadRepository repository;
    private final BaseService services;


    @Override
    public TranslationPayload add(TranslationContent content, Integer dialect, String value) {

        TranslationPayload payload = fetchByValueAndContent(content,value).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .content(content)
                        .value(value)
                .build());

        Dialect dialectEntity = ObjectUtils.isEmpty(dialect)? null: services.getDialectService().fetchEntity(dialect).orElseThrow();

        if(!ObjectUtils.isEmpty(dialect) && !payload.getDialects().contains(dialectEntity)){
            payload.getDialects().add(dialectEntity);
        }

        payload = repository.save(payload);
        return payload;
    }

    @Override
    public Collection<TranslationPayload> update(
            TranslationContent content,
            Dialect dialect,
            Integer rank) {

        Collection<TranslationPayload> payloads = fetchByContent(content);
        Collection<TranslationPayload> filtered = payloads.stream().filter(p-> p.getContent().equals(content))
                .collect(Collectors.toList());

        if (ObjectUtils.isEmpty(filtered)) {
            payloads.forEach(x -> x.getDialects().add(dialect));
        }

        return repository.saveAll(payloads);
    }

    private Optional<TranslationPayload> fetchByValueAndContent(TranslationContent content, String value) {
        return repository.findByValueAndContent(value,content);
    }

    @Override
    public Optional<TranslationPayload> fetchByValueAndContent(Content content, String value) {
        return Optional.empty();
    }


    private Collection<TranslationPayload> fetchByContent(TranslationContent content) {
        return  repository.findByContent(content);
    }


    @Override
    public TranslationPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
        TranslationPayload entity = fetchByOrdinalAndDialect(ordinal,dialect).orElseThrow();
        Sound soundEntity =  services.getSoundService().fetchEntity(sound).orElseThrow();
        entity.getSounds().add(soundEntity);
        return repository.save(entity);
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


    private Optional<TranslationPayload> fetchByOrdinalAndDialect(Integer ordinal, Integer dialect) {
        return repository.findByOrdinalAndDialects_ordinal(ordinal,dialect);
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
