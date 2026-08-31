package com.saint.kris.repository.facade;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Trait;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TraitRepositoryFacade<E extends Trait,D extends TraitDao> extends JpaRepository<E,UUID> {
    Optional<E> findByPayload(Payload payload);

    Optional<D> findProjectedBySku(UUID sku);

    Collection<D> findAllProjectedBySkuIn(List<UUID> skus);

    Collection<D> findAllProjectedBy();

    Collection<D> findAllProjectedBySkuInAndDialectSkuIn(List<UUID> identifiers, List<UUID> dialects);

    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    E save( Trait trait);
}
