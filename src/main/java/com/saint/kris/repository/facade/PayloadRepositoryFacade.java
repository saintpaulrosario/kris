package com.saint.kris.repository.facade;

import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationPayload;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends TranslationPayload,D>{
    Optional<E> findBySku(UUID sku, String type);

    Optional<E> findByOrdinal(Integer ordinal, String type);

    Optional<D> findProjectedBySku(UUID sku, String type);

    Optional<D> findProjectedByOrdinal(Integer ordinal, String type);
    Optional<E> findByContents(TranslationContent content);
}
