package com.saint.kris.repository.facade;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends Payload,D extends PayloadDao>{
    Optional<E> findBySku(UUID sku);

    Collection<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Collection<D> findProjectedByOrdinal(Integer ordinal);

    Optional<E> findByOrdinalAndValueAndContent_Script_Ordinal(Integer ordinal, String value, Integer script);

    Collection<E> findByOrdinalAndContent_Script_ordinal(Integer ordinal, Integer script);

    Optional<TranslationPayload> findByOrdinalAndDialects_ordinal(Integer ordinal, Integer dialect);
}
