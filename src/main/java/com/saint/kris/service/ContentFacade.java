package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;


@Service
public abstract class ContentFacade<W extends Translation, T extends Text, E extends Content,D extends ContentDao> {
    @Transactional
    public abstract E add(Script script,T text,String payload);

    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Page<D> fetchAll(Integer page, Integer size);
    public  abstract Optional<E> fetchOrdinalAndScript(Integer ordinal , Integer script);
    @Transactional
    public abstract E update(TranslationText text, Integer rank, Integer language, Integer dialect);
}
