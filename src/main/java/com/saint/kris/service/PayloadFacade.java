package com.saint.kris.service;

import com.saint.kris.entity.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;


public abstract class PayloadFacade<W extends Instruction ,T extends Text,C extends Content ,E,D> {


    @Transactional
    public abstract E add(W word,Script script, T text, C content, String value);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Optional<E> fetchByOrdinalAndScript(Integer ordinal, Integer script);

    @Transactional
    public abstract E add(WordContent content, Integer rank, Script scriptEntity, Language languageEntity, Integer dialect);

    public abstract Optional<E> fetchByOrdinalScriptLanguageAndDialect(Integer ordinal, Integer script, Integer language,Integer dialect);
    public abstract boolean existsByOrdinalScriptLanguageAndDialect(Integer ordinal, Integer script, Integer language,Integer dialect);
    public abstract Optional<C> fetchBySkuLanguageAndDialect(String sku, String language,String dialect);
    public abstract boolean existsByOrdinalAndScript(Integer ordinal, Integer script);
}
