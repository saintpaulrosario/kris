package com.saint.kris.service.facade;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.AudioService;
import com.saint.kris.service.DialectService;
import com.saint.kris.service.LanguageService;
import com.saint.kris.service.base.BaseService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Getter
public abstract class PayloadServiceFacade<E extends Payload, D extends PayloadDao> {
    private final PayloadRepositoryFacade<E,D> repository;
    private final AudioService audioService;
    private final DialectService dialectService;
    private final BaseService services;

    public String getChecksum(String value){
        value = value.trim().toUpperCase(Locale.ROOT);
        String checkSum =  DigestUtils.md5DigestAsHex(value.getBytes(StandardCharsets.UTF_8));
        return  checkSum;
    }

    public  abstract E add(Content content,String value);

    public Optional<E> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    public Collection<E> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }


    public abstract E add(Integer ordinal, Integer definition,
                                Integer script, Integer dialect,String value);

    public Optional<D> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }


    public Collection<D> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    public  abstract E update(Integer row, Content content, String text, Language language, Integer dialect);

    public E addSound(Integer ordinal, Integer dialect, Integer sound) {
        return null;
    }


    public Collection<IdentifierDao> fetchAll(Example<E> example) {
        return repository.getAllProjectedBy(example);
    }

    public Collection<D> fetch(Collection<UUID> identifiers) {
        return repository.findAllProjectedBySkuIn(identifiers);
    }

    public Collection<D> fetch(Collection<UUID> identifiers, Set<UUID> dialects) {
        return repository.findAllProjectedBySkuInAndDialects_skuIn(identifiers,dialects);
    }


    public Collection<D> fetchAll() {
        return repository.findAllProjectedBy();
    }


    public Collection<D> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts) {
        //return repository.fetchAllProjectedBySkuInAndContent
        return List.of();
    }


    public Collection<D> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByScripts(Set<UUID> scripts) {
        return List.of();
    }


    public Collection<D> fetchAllByLanguages(Set<UUID> languages) {
        return List.of();
    }


    public Collection<D> fetchAllByDialects(Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }


    public Collection<D> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }


    public Collection<D> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects) {
        return List.of();
    }

    public Collection<D> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }


    public Collection<D> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects) {
        return List.of();
    }

    public Optional<E> fetchByContentAndValue(Content content, String value) {
        value = value.trim().toUpperCase(Locale.ROOT);
        String checkSum =  DigestUtils.md5DigestAsHex(value.getBytes(StandardCharsets.UTF_8));
        return repository.findByCheckSumAndContent(checkSum,content);
    }


    public Collection<E> fetchByContent(Content content) {
        return repository.findByContent(content);
    }

    public Optional<E> fetchByOrdinalAndDialect(Integer ordinal, Dialect dialect) {
        return repository.findByOrdinalAndDialectsIn(ordinal, Collections.singletonList(dialect));
    }

    public Collection<D> findAllProjectedBy() {
        return repository.findAllProjectedByAndLanguageNotNull();
    }

    public Collection<D> findAllProjectedBySkuIn(Collection<UUID> skus) {
        return repository.findAllProjectedBySkuIn(skus);
    }

    @Transactional
    public  abstract E addType(Integer ordinal, Integer script, String value, Integer type);
}
