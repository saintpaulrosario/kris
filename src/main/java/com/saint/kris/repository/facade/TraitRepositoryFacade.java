package com.saint.kris.repository.facade;

import com.saint.kris.dao.TranslationTraitDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.TranslationTrait;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TraitRepositoryFacade<E,D> {
    Optional<E> findByPayload(Payload payload);

    Optional<D> findProjectedBySku(UUID sku);

    Collection<D> findAllProjectedBySkuIn(List<UUID> skus);

    Collection<D> findAllProjectedBy();
}
