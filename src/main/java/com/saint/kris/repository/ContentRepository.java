package com.saint.kris.repository;

import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);
    Optional<Content> findByOrdinalAndPayload(Integer ordinal, String payload);

    Optional<Content> findByOrdinalAndPayloadAndScript_ordinal(Integer ordinal, String payload,Integer scriptOrdinal);

    Optional<Content> findByOrdinalAndScript_ordinal(Integer ordinal, Integer ordinal1);
}
