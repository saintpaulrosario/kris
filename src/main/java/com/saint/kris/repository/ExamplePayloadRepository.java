package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExamplePayloadRepository extends  JpaRepository<ExamplePayload, UUID> {

    @Query("""
            select p from Payload p
            where p.script.ordinal = ?1 and p.language.ordinal = ?2 and p.dialect.ordinal = ?3 and p.text.ordinal = ?4 and p.content.ordinal = ?5""")
    Optional<ExamplePayload> findByScriptAndLanguageAndDialectAndTextAndContent(Integer ordinal, Integer language, Integer dialect, Integer text, Integer content);

    @Query("""
            select p from Payload p
            where p.script = ?1 and p.language = ?2 and p.dialect = ?3 and p.text = ?4 and p.content = ?5""")
    Optional<ExamplePayload> findByScriptAndLanguageAndDialectAndTextAndContent(Script script, Language language, Dialect dialect, Text text, Content content);     //findPayloadByScript_OrdinalAndLanguage_OrdinalAndDialect_OrdinalAndText_OrdinalAndContent_Ordinal

    Optional<ExamplePayload> findByValueAndContent(String value, Content content);

    Optional<ExamplePayload> findByValueAndRankAndContent(String value, Integer rank, Content content);

//    @Query("""
//            select p from Payload p
//            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.language.ordinal = ?4 and p.dialect.ordinal = ?5""")
//    Optional<ExamplePayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer ordinal1, Integer ordinal2, Integer ordinal3);

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    Collection<PayloadDao> findProjectedByExamplesNotEmpty();


    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.content = ?3 and p.dialect= ?4""")
    Optional<ExamplePayload> findByOrdinalRankContentAndDialect(Integer ordinal, Integer rank, Content content,Dialect dialect);

    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script = ?3 and p.language = ?4 and p.dialect = ?5""")
    Optional<ExamplePayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Script script, Language language, Dialect dialect);

    @Query("""
            select p from Payload p
            where p.rank = ?1 and p.text = ?2 and p.script = ?3 and p.language = ?4 and p.dialect = ?5""")
    Optional<ExamplePayload> findByRankTextScriptLanguageAndDialect(Integer rank, Text text, Script script, Language language, Dialect dialect);

    @Query("""
            select p from Payload p
            where p.rank = ?1 and p.word = ?2 and p.text = ?3 and p.script = ?4 and p.language = ?5 and p.dialect = ?6""")
    Optional<ExamplePayload> findByRankWordTextScriptLanguageAndDialect(Integer rank, Word word, Text text, Script script, Language language, Dialect dialect);
}
