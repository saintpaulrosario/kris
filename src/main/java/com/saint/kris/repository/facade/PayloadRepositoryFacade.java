package com.saint.kris.repository.facade;

import com.saint.kris.entity.WordPayload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends WordPayload,D> extends JpaRepository<E ,UUID> {
    Optional<E> findBySku(UUID sku, String type);

    Optional<E> findByOrdinal(Integer ordinal, String type);

    Optional<D> findProjectedBySku(UUID sku, String type);

    Optional<D> findProjectedByOrdinal(Integer ordinal, String type);

}
