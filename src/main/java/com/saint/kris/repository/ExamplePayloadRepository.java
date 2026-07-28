package com.saint.kris.repository;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExamplePayloadRepository extends  JpaRepository<ExamplePayload, UUID> {

    @Override
    @Lock(LockModeType.PESSIMISTIC_FORCE_INCREMENT)
    <S extends ExamplePayload> S save(S entity);


//    @Query("""
//            select p from ExamplePayload p where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.language.ordinal = ?4 and p.dialect.ordinal= ?5 and p.type= ?6""")
//    Optional<ExamplePayload> findByOrdinalRankScriptLanguageDialectAndType(Integer ordinal, int rank, Integer script,
//                                                                           Integer language, Integer dialect, String type);

//    @Query("""
//            select p from ExamplePayload p where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.type= ?4""")
//    Optional<ExamplePayload> findByOrdinalRankScriptAndType(Integer ordinal, Integer rank, Integer script, String type);

    @Query("""
            select p from ExamplePayload p where p.ordinal = ?1 and p.script.ordinal = ?2 and p.type= ?3""")
    Optional<ExamplePayload> findByOrdinalScriptAndType(Integer ordinal, Integer script, String type);

    Optional<ExamplePayloadDao> findProjectedByOrdinalAndType(Integer ordinal, String example);

    Optional<ExamplePayloadDao> findProjectedBySkuAndType(UUID sku, String example);

    Optional<ExamplePayload> findByOrdinalAndType(Integer ordinal, String example);

    Optional<ExamplePayload> findBySkuAndType(UUID sku, String example);

    Collection<ExamplePayloadDao> findAllProjectedByType(String type);

    @Query("""
            select e from ExamplePayload e
            where e.ordinal = ?1 and e.rank = ?2 and e.type = ?3 and e.script.ordinal = ?4 and e.content.language.ordinal = ?5""")
    Optional<ExamplePayload> fetchByOrdinalRankTypeScriptAndLanguage(Integer ordinal, Integer rank, String type, Integer script, Integer language);

//        @Query("""
//            select p from ExamplePayload p where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and p.dialects and p.type= ?4""")
//    Optional<ExamplePayload> fetchByOrdinalRankScriptAndDialect(Integer ordinal, Integer script, Integer language, String word);
}
