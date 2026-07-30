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
public abstract class ContentFacade<W extends Word, T extends Text, E extends Content,D extends ContentDao> {
    @Transactional
    public abstract E add(T text,String payload);

    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Page<D> fetchAll(Integer page, Integer size);

    @Transactional
    public abstract E update(WordText text, Integer rank, Integer language, Integer dialect);
}
