package com.saint.kris.repository;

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

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    @Override
    @Lock(LockModeType.PESSIMISTIC_FORCE_INCREMENT)
    <S extends ExamplePayload> S save(S entity);


    @Query("""
            select p from ExamplePayload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script = ?3 and p.language = ?4 and p.dialect= ?5""")
    Optional<ExamplePayload> findByOrdinalRankScriptLanguageDialect(Integer ordinal, int rank,
                                                                    int script, int language, int dialect);

    @Query("""
            select p from ExamplePayload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script = ?3 and p.language = ?4 and p.dialect= ?5""")
    Optional<ExamplePayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, int rank, Integer script, Integer language, Integer dialect);
}
