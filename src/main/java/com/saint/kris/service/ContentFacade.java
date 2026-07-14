package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


@RequiredArgsConstructor
@Getter
public abstract class ContentFacade<C,V> {
    private final BaseService services;

    abstract Optional<C> findByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language);

    @Transactional
    abstract C add(Word word, Word script, Word language, Word dialect,
                   Text text, Integer row, String body, Integer rank, Integer root, Types type);
}
