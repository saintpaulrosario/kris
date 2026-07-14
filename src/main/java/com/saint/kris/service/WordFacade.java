package com.saint.kris.service;

import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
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
                          Integer rank, String payload, Integer root, Types type);

    public abstract Optional<V> fetch(Integer ordinal);
    public abstract Optional<V> fetch(UUID sku);
    public abstract Collection<V> fetchAll();

   public abstract Optional<T> fetchEntity(Integer ordinal);
   public abstract Optional<T> fetchEntity(UUID sku);

}
