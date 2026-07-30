package com.saint.kris.repository.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ContentRepositoryFacade<E extends Content,D extends ContentDao>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    @Query("""
    select c
    from Content c
    join c.languages l
    where c.ordinal = ?1
      and c.script.ordinal = ?2
      and l.ordinal = ?3
    """)
    Optional<E> findByOrdinalScriptLanguage(
            Integer ordinal,
            Integer script,
            Integer language
    );
    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2""")
    Optional<E> findByOrdinalScript(Integer ordinal, Integer script);

}
