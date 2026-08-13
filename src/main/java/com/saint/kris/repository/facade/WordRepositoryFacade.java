package com.saint.kris.repository.facade;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface WordRepositoryFacade<E,D> {
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedBySku(Integer sku);
    Optional<E> findBySku(UUID sku);
    Optional<E> findByOrdinal(Integer ordinal);
    Page<D> findAllProjectedBy(Pageable pageable);
    //Page<WordDetailDao> getAllProjectedBy(Pageable pageable);


    Page<D> findAllProjectedBy(Example<D> example, Pageable pageable);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
}
