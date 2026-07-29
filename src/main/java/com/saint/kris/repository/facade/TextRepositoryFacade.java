package com.saint.kris.repository.facade;

import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TextRepositoryFacade<E extends Text,D> extends JpaRepository<Text, UUID> {
    Optional<E> findByOrdinalAndType(Integer ordinal, String type);
    @Query("""
        select e from Text e where e.ordinal = ?1 and e.script.ordinal = ?2""")
    Optional<E> findByOrdinalAndScriptAndType(Integer ordinal, Integer script, String type);

    Optional<D> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Collection<D> findAllProjectedByType(String type);

    Optional<D> findProjectedBySkuAndType(UUID sku, String type);

    Optional<E> findBySkuAndType(UUID sku,String type);

}
