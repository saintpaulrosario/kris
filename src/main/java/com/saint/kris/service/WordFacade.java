package com.saint.kris.service;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Getter
@RequiredArgsConstructor
public abstract class WordFacade<E,D> {
    public abstract Optional<D> fetch(Integer ordinal);

    public abstract Optional<D> fetch(UUID sku);

    public abstract Optional<E> fetchEntity(Integer ordinal);

    public abstract Optional<E> fetchEntity(UUID sku);

    public abstract Page<D> fetchAll(Integer page, Integer size, List<UUID> scripts);

    @Transactional
    public abstract E add(
            Integer ordinal,
            Integer script,
            Integer language,
            Integer dialect,
            String payload
    );

    @Transactional
   public abstract E update(Integer ordinal1, Integer ordinal2);

    public abstract E addImage(Integer ordinal,Integer image);

    public abstract Page<D> fetchAll(Integer page, Integer size);
}
