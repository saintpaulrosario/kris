package com.saint.kris.service;

import com.saint.kris.entity.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public abstract class TextFacade<T,V> {
    private final BaseService services;

    public abstract T add(Word word, Word script,String payload);

    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<T> fetchEntity(Integer ordinal);
    public abstract Optional<T> fetchEntity(UUID sku);
    public abstract Optional<T> fetchByOrdinalAndScript(Integer ordinal, Integer script);
    public  abstract Collection<V> fetchAll();
    public abstract Optional<T> fetchEntityAndText(Integer ordinal, String text);
    public abstract Page<V> fetchAll(Integer page, Integer size);

    public abstract Optional<T> fetchByOrdinalTextAndScript(Integer ordinal,String text,Integer script);
}
