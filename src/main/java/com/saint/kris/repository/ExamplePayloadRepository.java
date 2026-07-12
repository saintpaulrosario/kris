package com.saint.kris.repository;

import com.saint.kris.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ExamplePayloadRepository extends JpaRepository<ExamplePayload, UUID> {
    Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(int ordinal, int rank, Script script, Language language, Dialect dialect);
}
