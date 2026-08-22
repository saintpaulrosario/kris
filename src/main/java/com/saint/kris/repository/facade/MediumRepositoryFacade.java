package com.saint.kris.repository.facade;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface MediumRepositoryFacade<E extends Medium,D extends MediumDao> extends JpaRepository<E , UUID> {

    boolean existsByCheckSum(String checkSum);


    Collection<D> findAllProjectedBy();

    Collection<D> findAllProjectedBySkuIn(Collection<UUID> identifiers);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<E> findBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);
}
