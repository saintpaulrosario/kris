package com.saint.kris.repository.facade;

import com.saint.kris.dao.WordTextDao;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TextRepositoryFacade<E extends Text,D extends WordTextDao> {

    @Query("""
        select e from Text e where e.ordinal = ?1 and e.script.ordinal = ?2""")
    Optional<E> findByOrdinalAndScript(Integer ordinal, Integer script);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Collection<D> findAllProjectedBy();

    Optional<D> findProjectedBySku(UUID sku);

    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);
}
