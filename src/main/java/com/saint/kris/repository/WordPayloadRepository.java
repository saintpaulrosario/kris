package com.saint.kris.repository;

import com.saint.kris.dao.WordPayloadDao;
import com.saint.kris.entity.WordPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface WordPayloadRepository extends PayloadRepositoryFacade<WordPayload, WordPayloadDao>,
        JpaRepository<WordPayload, UUID> {


    @Query("""
            select w from WordPayload w inner join w.languages languages inner join w.dialects dialects
            where w.ordinal = ?1 and w.script.ordinal = ?2 and languages.ordinal = ?3 and dialects.ordinal = ?4""")
    @Override
    Optional<WordPayload> fetchEntityByOrdinalScriptDialectAndLanguage(Integer ordinal, Integer script, Integer language, Integer dialect);

    @Query("select (count(w) > 0) from WordPayload w where w.ordinal = :ordinal and w.script.ordinal = :script")
    @Override
    boolean existsByOrdinalAndScript(@Param("ordinal") Integer ordinal, @Param("script") Integer script);

    @Query("""
            select (count(w) >0) from WordPayload w inner join w.languages languages inner join w.dialects dialects
            where w.ordinal = ?1 and w.script.ordinal = ?2 and languages.ordinal = ?3 and dialects.ordinal = ?4""")
    @Override
    boolean existsByOrdinalScriptLanguageAndDialect(Integer ordinal,Integer script,
                                                     Integer language,Integer dialect);
}
