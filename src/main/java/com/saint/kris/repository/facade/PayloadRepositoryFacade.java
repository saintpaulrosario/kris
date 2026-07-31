package com.saint.kris.repository.facade;

import com.saint.kris.entity.WordContent;
import com.saint.kris.entity.WordPayload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends WordPayload,D>{
    Optional<E> findBySku(UUID sku, String type);

    Optional<E> findByOrdinal(Integer ordinal, String type);

    Optional<D> findProjectedBySku(UUID sku, String type);

    Optional<D> findProjectedByOrdinal(Integer ordinal, String type);
    Optional<E> findByContents(WordContent content);
}
