package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public  abstract class PayloadFacade<P,V> {


    @Transactional
    public abstract P add(@NonNull Word word, @NonNull Word script, Word language, Word dialect, Text text,
                                Content content, Integer row, String value, Integer rank, Integer root);

    public abstract Optional<P> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect);

    public abstract Optional<P> fetchEntity(UUID sku);
    public abstract Optional<P> fetchEntity(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Collection<V> fetchAll();
    public abstract Optional<P> fetchByOrdinalRankLanguageAndDialect(Integer word, Integer wordRank, Integer language, Integer dialect);

    @Transactional
    public abstract P add(Integer ordinal, Integer rank, Integer soundOrdinal, Integer soundRank, Integer dialect);
    public  abstract Optional<P> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect);

    public abstract Optional<Payload> fetchByScriptandOrdinal(Integer script, Integer ordinal);

    public abstract Optional<Payload> fetchByScriptAndValue(Integer script, String value);
}
