package com.saint.kris.repository.facade;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TextRepositoryFacade<T,D> extends JpaRepository<T, UUID> {
    Optional<T> findByOrdinalAndType(Integer ordinal, String type);
    @Query("""
        select t from T t where t.ordinal = ?1 and t.script.ordinal = ?2""")
    Optional<T> findByOrdinalAndScriptAndType(Integer ordinal, Integer script, String type);

    Optional<D> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Collection<D> findAllProjectedByType(String type);

    Optional<D> findProjectedBySkuAndType(UUID sku, String type);

    Optional<T> findBySkuAndType(UUID sku,String type);

}
