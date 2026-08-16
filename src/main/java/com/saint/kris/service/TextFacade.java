package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

public abstract class TextFacade<W extends Word, E extends Text ,D extends TextDao> {

    @Transactional
    public abstract E add(W word, Integer script, Integer language, Integer dialect, String payload);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchByWordAndScript(Word word, Integer script);
    public  abstract Collection<D> fetchAll();

    public abstract Collection<IdentifierDao> findAllProjectedBy(Example<E> example);

    public abstract Collection<D> fetchAllByWordAndScripts(UUID sku, List<UUID> scripts);

    public abstract Collection<D> fetch(Collection<UUID> skus, Set<UUID> scripts);

    public abstract Collection<TextDao> fetch(Collection<UUID> skus);
}
