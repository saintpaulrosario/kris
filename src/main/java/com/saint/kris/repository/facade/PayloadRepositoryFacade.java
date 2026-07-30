package com.saint.kris.repository.facade;

import com.saint.kris.entity.WordPayload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepositoryFacade<E extends WordPayload,D>{
    Optional<E> findBySku(UUID sku, String type);

    Optional<E> findByOrdinal(Integer ordinal, String type);

    Optional<D> findProjectedBySku(UUID sku, String type);

    Optional<D> findProjectedByOrdinal(Integer ordinal, String type);


    @Query("""
            select w from E w inner join w.languages languages inner join w.dialects dialects
            where w.ordinal = ?1 and w.script.ordinal = ?2 and languages.ordinal = ?3 and dialects.ordinal = ?4""")
    Optional<WordPayload> fetchEntityByOrdinalScriptDialectAndLanguage(Integer ordinal, Integer ordinal1, Integer ordinal2, Integer ordinal3);

    boolean existsByOrdinalAndScript(Integer ordinal, Integer script);

    boolean existsByOrdinalScriptLanguageAndDialect(Integer ordinal, Integer script, Integer language, Integer dialect);
}
