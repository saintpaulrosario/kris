package com.saint.kris.service;

import com.saint.kris.entity.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;


public abstract class PayloadFacade<C extends Content ,E,D> {


    @Transactional
    public abstract E add(C content, String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
   public abstract Optional<TranslationPayload> fetchByContent(C content);
    @Transactional
    public abstract E update(C content, Integer rank, Integer dialect);

}
