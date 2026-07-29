package com.saint.kris.service;

import com.saint.kris.entity.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;


public  abstract class PayloadFacade<W,E,D> {


    @Transactional
    public abstract E add(W word,Script script, Text text, Content content, String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Optional<WordPayload> fetchByOrdinalAndScript(Integer ordinal, Integer script);
}
