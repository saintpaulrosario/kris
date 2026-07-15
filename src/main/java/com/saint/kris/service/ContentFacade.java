package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;


@RequiredArgsConstructor
@Getter
public abstract class ContentFacade<C,V> {
    private final BaseService services;

    abstract Optional<C> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language);

    @Transactional
    abstract C add(Word word, Word script, Word language, Word dialect,
                   Text text, Integer row, String body, Integer rank, Integer root, Types type);

    public abstract Optional<C> fetchByOrdinalAndScript(Integer ordinal, Integer script);
    public abstract Optional<C> fetchEntity(UUID sku);
    public abstract Optional<C> fetchEntity(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Collection<V> fetchAll();
}
