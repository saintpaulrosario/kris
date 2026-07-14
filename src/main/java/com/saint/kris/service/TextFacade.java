package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public abstract class TextFacade<T,V> {
    private final BaseService services;

    public abstract T add(Word word, Word script, Word language, Word dialect, Integer row,
                          String payload, Integer rank, Integer root, Types type);

    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<T> fetchEntity(Integer ordinal);
    public abstract Optional<T> fetchEntity(UUID sku);
    public abstract Optional<T> findByOrdinalAndScript(Integer ordinal, Integer script);
    public  abstract Collection<V> fetchAll();
}
