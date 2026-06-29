package com.saint.kris.repository;

import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);
    Optional<Content> findByOrdinalAndPayloadAndPlaceHolder(Integer ordinal, String payload, Boolean placeHolder);
}
