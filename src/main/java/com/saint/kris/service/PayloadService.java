package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PayloadService extends PayloadFacade<Text, Content, Payload, PayloadDao> {
    private final PayloadRepository repository;
    private final BaseService services;

    @Override
    public Payload add(Content content, Integer dialect, String value) {
       Payload payload = repository.findByValueAndContent(value,content)
               .orElse(Payload.builder()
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
    public Optional<Payload> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Collection<Payload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<PayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<PayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }


    @Override
    public Collection<Payload> update( Content content,  Dialect dialect, Integer rank) {
        return List.of();
    }

    @Override
    public Payload addSound(Integer ordinal, Integer dialect, Integer sound) {
        return null;
    }

    @Override
    public Collection<IdentifierDao> fetchAll(Example<Payload> example) {
        return repository.getAllProjectedBy(example);
    }

    @Override
    public Collection<PayloadDao> fetch(Collection<UUID> identifiers) {
        return repository.findAllProjectedBySkuIn(identifiers);
    }

    @Override
    public Collection<PayloadDao> fetch(Collection<UUID> identifiers, Set<UUID> dialects) {
        return repository.findAllProjectedBySkuInAndDialects_skuIn(identifiers,dialects);
    }

    @Override
    public Collection<PayloadDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Collection<PayloadDao> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts) {
        //return repository.fetchAllProjectedBySkuInAndContent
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
    public Optional<Payload> fetchByValueAndContent(Content content, String value) {
        return repository.findByValueAndContent(value,content);
    }

}
