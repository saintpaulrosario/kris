package com.saint.kris.repository;

import com.saint.kris.entity.Image;

import java.util.Optional;
import java.util.UUID;

public interface MediumRepositoryFacade <E,D> {
    Optional<E> findByCheckSum(String checkSum);
    Optional<E> findByOrdinal(Integer ordinal);
    Optional<E> findBySku(UUID sku);
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedByOrdinal(Integer sku);


    boolean existsByCheckSum(String checkSum);
}
