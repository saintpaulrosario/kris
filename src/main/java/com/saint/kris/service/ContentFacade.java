package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Service
public abstract class ContentFacade<T extends Text, E extends Content,D extends ContentDao> {
    @Transactional
    public abstract E add(T text, Integer language, Integer dialect, String payload);

    @Transactional
    public abstract E update(T text, Integer rank, Integer language, Integer dialect);

    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Page<D> fetchAll(Integer page, Integer size);
    public  abstract Optional<E> fetchOrdinalAndScript(Integer ordinal , Integer script);


    public abstract Collection<D> fetch(Collection<UUID> identifiers);

    public abstract Collection<D> fetch(Collection<UUID> identifiers, Set<UUID> languages);

    public abstract Collection<D> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts);

    public abstract Collection<D> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages);

    public abstract Collection<D> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages);

    public abstract Collection<D> fetchAll();

   public abstract Optional<E> fetchByText(T text);
}
