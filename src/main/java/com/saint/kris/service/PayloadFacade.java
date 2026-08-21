package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


public abstract class PayloadFacade<E extends Payload,D extends PayloadDao> {


    @Transactional
    public abstract E add(Content content,String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Collection<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Collection<D> fetch(Integer ordinal);

    @Transactional
    public abstract E update(Content content, String text,Integer dialect);

    public abstract E addSound(Integer ordinal, Integer dialect, Integer sound);

    public abstract Collection<IdentifierDao> fetchAll(Example<E> of);

    public abstract Collection<D> fetch(Collection<UUID> identifiers);

    public abstract Collection<D> fetch(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<D> fetchAll();

    public abstract Collection<D> fetchAllByIdentifiersScriptsSkus(Collection<UUID> identifiers, Set<UUID> scripts);

    public abstract Collection<D> fetchAllByIdentifiersAndDialectsSkus(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByIdentifiersAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByIdentifiersScriptsDialectsAndLanguagesSkus(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByScripts(Set<UUID> scripts);

    public abstract Collection<D> fetchAllByLanguages(Set<UUID> languages);

    public  abstract Collection<D> fetchAllByDialects(Set<UUID> dialects);

    public  abstract Collection<D> fetchAllByScriptsAndLanguages(Set<UUID> scripts, Set<UUID> languages);

    public abstract Collection<D> fetchAllByScriptsAndDialects(Set<UUID> scripts, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByLanguagesAndDialects(Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByIdentifiersLanguagesAndDialects(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByIdentifiersScriptsAndDialects(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> dialects);

    public abstract Collection<D> fetchAllByIdentifiersScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages);

    public abstract Collection<D> fetchAllByScriptsLanguagesAndDialects(Set<UUID> scripts, Set<UUID> languages, Set<UUID> dialects);

    public abstract Optional<E> fetchByContentAndValue(Content content, String value);

    public  abstract Collection<E> fetchByContent(Content content);
}
