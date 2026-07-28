package com.saint.kris.repository;

import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.Payload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface DefinitionPayloadRepository extends JpaRepository<DefinitionPayload, UUID> {

    @Query("""
            select p from DefinitionPayload p inner join p.languages languages inner join p.dialects dialects
            where p.ordinal = ?1 and p.rank = ?2 and p.script.ordinal = ?3 and languages.ordinal = ?4 and dialects.ordinal = ?5""")
    Optional<Payload> fetchByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect);
}
