package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;


@RequiredArgsConstructor
@Getter
public abstract class ContentFacade<C,V,T> {
    private final BaseService services;

    abstract Optional<C> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language);

    @Transactional
    public abstract C add(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect,String text);

    public abstract Optional<C> fetchByOrdinalTextAndLanguage(Integer ordinal,T text,Word language);
    public abstract Optional<C> fetchEntity(UUID sku);
    public abstract Optional<C> fetchEntity(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Collection<V> fetchAll();

    public abstract Page<V> fetchAll(Integer page, Integer size);

    public abstract C add(Word word, Word script, Text textEntity, String text);

}
