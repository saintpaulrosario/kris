package com.saint.kris.repository.facade;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<C extends Content, E extends Payload,D extends PayloadDao>{
    Optional<E> findBySku(UUID sku);

    Collection<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Collection<D> findProjectedByOrdinal(Integer ordinal);

    Collection<IdentifierDao> getAllProjectedBy(Example<E> example);

    Collection<D> findAllByContent_SkuAndContent_Languages_SkuAndDialects_SkuIn(UUID content, UUID language, Collection<UUID> dialects);

    Collection<PayloadDao> findAllByContent_SkuAndContent_Languages_SkuIs(UUID content, UUID language);
}
