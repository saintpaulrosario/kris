package com.saint.kris.service;

import com.saint.kris.entity.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;


@RequiredArgsConstructor
@Getter
public abstract class ContentFacade {
    private final BaseService services;

    abstract Content findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language);

    @Transactional
    abstract Content add(Word word, Script script, Language language, Dialect dialect,
                       Text text, Integer row, String body, Integer rank);
}
