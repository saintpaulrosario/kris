package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PayloadRepository extends JpaRepository<Payload, UUID> {

    @Query("""
            select p from Payload p
            where p.script.ordinal = ?1 and p.language.ordinal = ?2 and p.dialect.ordinal = ?3 and p.text.ordinal = ?4 and p.content.ordinal = ?5""")
    Optional<Payload> findByScriptAndLanguageAndDialectAndTextAndContent(Integer ordinal, Integer language, Integer dialect, Integer text, Integer content);

    @Query("""
            select p from Payload p
            where p.script = ?1 and p.language = ?2 and p.dialect = ?3 and p.text = ?4 and p.content = ?5""")
    Optional<Payload> findByScriptAndLanguageAndDialectAndTextAndContent(Script script, Language language, Dialect dialect, Text text, Content content);     //findPayloadByScript_OrdinalAndLanguage_OrdinalAndDialect_OrdinalAndText_OrdinalAndContent_Ordinal

    Optional<Payload> findByValueAndContent(String value, Content content);

    Optional<Payload> findByValueAndRankAndContent(String value, Integer rank, Content content);

    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.language.ordinal = ?4 and p.dialect.ordinal = ?5""")
    Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer ordinal1, Integer ordinal2, Integer ordinal3);

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    Collection<PayloadDao> findProjectedByExamplesNotEmpty();


    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script = ?3 and p.language = ?4 and p.dialect= ?5""")
    Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(int ordinal, int rank, Script script, Language language, Dialect dialect);


    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.content = ?3  and p.dialect= ?4""")
    Optional<Payload> findByOrdinalRankContentAndDialect(Integer ordinal, Integer rank, Content content, Dialect dialect);
}
