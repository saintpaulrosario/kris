package com.saint.kris.repository;

import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNull;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);
    Optional<Content> findByOrdinalAndPayload(Integer ordinal, String payload);

    Optional<Content> findByOrdinalAndPayloadAndScript_ordinal(Integer ordinal, String payload,Integer scriptOrdinal);

    Optional<Content> findByOrdinalAndScript_ordinal(Integer ordinal, Integer ordinal1);

    Optional<Content> findByOrdinalAndRankAndDialects_ordinal(int ordinal, int dialect, int rank);

    Optional<Content> findByOrdinalAndRankAndDialects_OrdinalIn(Integer ordinal, Integer rank, List<Integer> dialects);

    Optional<Content> findByOrdinalAndRankAndDialects_Ordinal(int ordinal, int rank, int dialect);

    Optional<Content> findByOrdinalAndRankAndScript_Ordinal(Integer target, Integer rank, Integer script);

    Optional<Content> findByOrdinalAndRankAndScript_OrdinalAndDialects_Ordinal(Integer target, Integer rank, Integer script,Integer dialect);

   // Optional<Content> findByOrdinalAndRankAndScript_OrdinalAndDialects_OrdinalAndLanguageOrdinal(Integer target, Integer rank, Integer script, Integer dialect, Integer language);

    @Query("""
            select c from Content c inner join c.languages languages inner join c.dialects dialects
            where c.ordinal = ?1 and c.rank = ?2 and c.script.ordinal = ?3 and languages.ordinal = ?4 and dialects.ordinal = ?5""")
    @NonNull
    Optional<Content> findByyOrdinalRankScriptLanguageDialect(@NonNull Integer ordinal, @NonNull Integer rank,
                                                              @NonNull Integer ordinal1, @NonNull Integer ordinal2, @NonNull Integer ordinal3);

    Optional<Content> findEntityByIdentifier(Integer textOrdinal, Integer scriptOrdinal, Integer languageOrdinal);
}
