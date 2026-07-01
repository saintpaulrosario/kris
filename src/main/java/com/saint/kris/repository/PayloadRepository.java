package com.saint.kris.repository;

import com.saint.kris.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PayloadRepository extends JpaRepository<Payload, UUID> {
    Optional<Payload> findByScriptLanguageDialectAndTextAndContent(Script script, Language language, Dialect dialect, Content content, Text text, Integer rank);
}
