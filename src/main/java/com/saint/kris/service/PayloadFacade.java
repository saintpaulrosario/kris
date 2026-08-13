package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


public abstract class PayloadFacade<T extends Text,C extends Content,E extends Payload,D extends PayloadDao> {


    @Transactional
    public abstract E add(C content, Integer dialect, String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Collection<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Collection<D> fetch(Integer ordinal);

    @Transactional
    public abstract Collection<E> update(C content,Dialect dialect,  Integer rank);

    public abstract E addSound(Integer ordinal, Integer dialect, Integer sound);

    public abstract Collection<IdentifierDao> fetchAll(Example<E> of);

    public abstract Collection<D> fetchAllByContentLanguageAndDialects(UUID content, UUID language, List<UUID> dialects);

    public abstract Collection<PayloadDao> fetchAllByContentLanguage(UUID content, UUID language);
}
