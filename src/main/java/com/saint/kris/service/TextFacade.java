package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public abstract class TextFacade<W,T,V> {
    private final BaseService services;

    @Transactional
    public abstract T add(W word, Word script, Word language, Word dialect, Integer row,
                          String payload, Integer rank, Integer root);

    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<T> fetchEntity(Integer ordinal);
    public abstract Optional<T> fetchEntity(UUID sku);
    public abstract Optional<T> fetchByOrdinalAndScript(Integer ordinal, Integer script);
    public  abstract Collection<V> fetchAll();
}
