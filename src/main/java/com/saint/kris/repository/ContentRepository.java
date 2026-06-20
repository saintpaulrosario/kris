package com.saint.kris.repository;

import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContentRepository extends JpaRepository<Content, Long> {
    Optional<Content> findByOrdinal(Integer ordinal);
    Optional<Content> findByRowAndOrdinal(Integer row,Integer ordinal);

    Optional<Content>  findByOrdinalAndPayload(Integer ordinal,String payload);
}
