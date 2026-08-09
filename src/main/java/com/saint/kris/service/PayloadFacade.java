package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;


public abstract class PayloadFacade<T extends Text,C extends Content,E extends Payload,D extends PayloadDao> {


    @Transactional
    public abstract E add(Script script, T text, C content, String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Collection<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Collection<D> fetch(Integer ordinal);

    @Transactional
    public abstract Collection<E> update(T text, C content, Language language, Dialect dialect,  Integer rank);

    public abstract E addSound(Integer ordinal, Integer dialect, Integer sound);

    public  abstract Optional<E> fetchByOrdinalScriptAndValue( Integer ordinal, Integer script,String value);

    public  abstract Collection<E> fetchByOrdinalAndScript(Integer ordinal,Integer script);
}
