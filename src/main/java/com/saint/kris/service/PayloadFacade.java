package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


public abstract class PayloadFacade<T extends Text,C extends Content,E extends Payload,D extends PayloadDao> {


    @Transactional
    public abstract E add(C content,String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Collection<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Collection<D> fetch(Integer ordinal);

    @Transactional
    public abstract E update(C content, String text,Integer dialect);

    public abstract E addSound(Integer ordinal, Integer dialect, Integer sound);

    public abstract Collection<IdentifierDao> fetchAll(Example<E> of);

    public abstract Collection<D> fetch(Collection<UUID> identifiers);

    public abstract Collection<D> fetch(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAll();

    public abstract Collection<PayloadDao> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByScripts(Set<UUID> scripts);

    public abstract Collection<PayloadDao> fetchAllByLanguages(Set<UUID> languages);

    public  abstract Collection<PayloadDao> fetchAllByDialects(Set<UUID> dialects);

    public  abstract Collection<PayloadDao> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages);

    public abstract Collection<PayloadDao> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages);

    public abstract Collection<PayloadDao> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects);

    public abstract Optional<E> fetchByContentAndValue(Content content, String value);

    public  abstract Collection<E> fetchByContent(Content content);
}
