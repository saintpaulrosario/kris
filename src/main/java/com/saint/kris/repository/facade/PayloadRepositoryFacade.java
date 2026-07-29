package com.saint.kris.repository.facade;

import com.saint.kris.entity.Payload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends Payload,D> extends JpaRepository<E ,UUID> {
    Optional<E> findBySkuAndType(UUID sku, String type);

    Optional<E> findByOrdinalAndType(Integer ordinal, String type);

    Optional<D> findProjectedBySkuAndType(UUID sku, String type);

    Optional<D> findProjectedByOrdinalAndType(Integer ordinal, String type);

}
