package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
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
            String payload
    );



    @Transactional
   public abstract E update(Integer ordinal1, Integer ordinal2);

    public abstract E addImage(Integer ordinal,Integer image);

    public abstract Page<D> fetchAll(Integer page, Integer size);

    public abstract Collection<D> fetch(List<UUID> identifiers);

    public abstract Page<DefinitionDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size);

    public abstract Page<DefinitionDao> fetchAllByIdentifierSkus(List<UUID> skus);
}
