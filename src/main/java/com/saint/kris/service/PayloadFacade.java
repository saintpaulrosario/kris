package com.saint.kris.service;

import com.saint.kris.entity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
public  abstract class PayloadFacade<P> {
    private final BaseService services;

    @Transactional
    public abstract Payload add(Word word, Script script, Language language, Dialect dialect, Text text,
                Content content, Integer row, String value, Integer rank);

    public abstract Optional<P> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect);
}
