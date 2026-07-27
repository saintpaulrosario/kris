package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepository extends JpaRepository<Payload, UUID> {

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    Collection<PayloadDao> findProjectedByExamplesNotEmpty();

    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.language.ordinal = ?4 and p.dialect.ordinal = ?5 and p.type = ?6""")
    Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect,String type);

    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.language.ordinal = ?4""")
    Optional<Payload> findByOrdinalRankScriptAndLanguage(Integer ordinal, Integer rank, Integer script,Integer language);

    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3""")
    Optional<Payload> findByOrdinalRankAndScript(Integer ordinal, Integer rank,Integer script);

    Optional<Payload> findBySkuAndType(UUID sku, String word);

    Optional<Payload> findByOrdinalAndType(Integer ordinal, String word);

    Optional<PayloadDao> findProjectedBySkuAndType(UUID sku, String word);

    Optional<PayloadDao> findProjectedByOrdinalAndType(Integer ordinal, String word);

    Collection<PayloadDao> findAllProjectedByType(String word);

    @Query("""
            select e from Payload e
            where e.ordinal = ?1 and e.rank = ?2 and e.language.ordinal = ?3 and e.dialect.ordinal = ?4 and e.type = ?5""")
    Optional<Payload> fetchByOrdinalRankLanguageAndDialect(Integer ordinal, Integer rank, Integer language, Integer dialect, String type);

    Optional<Payload> findByOrdinal(@Positive Integer ordinal);

    Optional<Payload> findByOrdinalAndRank(@Positive Integer ordinal, Integer rank);

    @Query("""
            select e from Payload e
            where e.ordinal = ?1 and e.rank = ?2 and e.content.ordinal = ?3  and e.type = ?4""")
    Optional<Payload> findByOrdinalRankAndContent(Integer ordinal, Integer rank, Integer content, String type);

    @Query("""
            select e from Payload e
            where e.ordinal = ?1 and e.rank = ?2 and e.dialect.ordinal = ?3 and e.type = ?4""")
    Optional<Payload> fetchByOrdinalRankDialectAndType(Integer ordinal, Integer rank, Integer dialect, String type);

    @Query("""
            select e from Payload e
            where e.ordinal = ?2 and e.script.ordinal = ?1 and e.type = ?3""")
    Optional<Payload> fetchByScriptOrdinalAndType(Integer script, Integer ordinal, String word);

    @Query("select p from Payload p where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3")
    Optional<Payload> fetchByOrdinalRankAndScript(Integer ordinal, Integer rank, Integer ordinal1);


    @Query("select p from Payload p where p.ordinal = ?1 and p.value = ?2 and p.script.ordinal = ?3")
    Optional<Payload> fetchByOrdinalValueAndScript(Integer ordinal, String payload, Integer script);
}
