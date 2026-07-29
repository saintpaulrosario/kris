package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;


@Service
public abstract class ContentFacade<W extends Word,E extends Content,D extends ContentDao> {


    abstract Optional<E> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language);

    @Transactional
    abstract E add(W word, Script script, Text text,String payload);

    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Page<D> fetchAll(Integer page, Integer size);
    public abstract Optional<E> fetchByOrdinalScript(Integer ordinal,Integer script);
}
