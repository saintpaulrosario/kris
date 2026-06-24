package com.saint.kris.repository;

import com.saint.kris.entity.Payload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepository extends JpaRepository<Payload, UUID> {
    Optional<Payload> findByOrdinalAndValue(Integer ordinal, String payload);

    boolean existsByOrdinalAndRank(Integer ordinal, Integer rank);

   // boolean existsByOrdinalAndRankAndScriptOrdinal(Integer ordinal, Integer rank);

    boolean existsByOrdinalAndRankAndScript_Ordinal(Integer ordinal, Integer rank, Integer scriptOrdinal);
}
