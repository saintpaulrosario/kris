package com.saint.kris.service;

import com.saint.kris.entity.Example;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class WordFacade<T,V> {
    private final BaseService services;

    @Transactional
    public abstract T add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
                          Integer rank, String payload, Integer root);

    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Collection<V> fetchAll();

    public abstract Page<V> fetchAllByMaya(Types maya,Integer page, Integer size);

   public abstract Optional<T> fetchEntity(Integer ordinal);
   public abstract Optional<T> fetchEntity(UUID sku);

    public abstract Page<V> fetchAll(Integer page, Integer size);

    public abstract Collection<V> fetchByWord(UUID sku);

    @Transactional
    public abstract T update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root);

    public  abstract T update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect);

    public  abstract T add(Integer ordinal,Integer mediumOrdinal, Integer mediumRank);
    public abstract T fetchByOrdinalRankAndDialect(Integer ordinal,Integer rank, Integer dialect);
}
