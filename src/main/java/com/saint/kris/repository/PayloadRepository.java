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

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    Collection<PayloadDao> findProjectedByExamplesNotEmpty();


    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.script = ?3 and p.language = ?4 and p.dialect= ?5""")
    Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(int ordinal, int rank, Script script, Language language, Dialect dialect);


    @Query("""
            select p from Payload p
            where p.ordinal = ?1 and p.rank = ?2 and p.content = ?3""")
    Optional<Payload> findByOrdinalRankContent(@Positive Integer ordinal, Integer rank, Content content);

    Optional<Payload>findByRankContentAndDialect(Integer rank, Content content, Dialect dialect);
}
