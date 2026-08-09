package com.saint.kris.repository.facade;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends Payload,D extends PayloadDao>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
}
