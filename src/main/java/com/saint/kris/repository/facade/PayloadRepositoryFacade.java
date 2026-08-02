package com.saint.kris.repository.facade;

import com.saint.kris.entity.Language;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.entity.TranslationText;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends TranslationPayload,D>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
    /// Optional<E> findByContents(TranslationContent content);
    ///

    Collection<TranslationPayload> findByContentsIn(Collection<TranslationContent> contents);
}
