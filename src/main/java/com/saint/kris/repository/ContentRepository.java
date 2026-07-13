package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import jakarta.validation.constraints.Positive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);

    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2 and c.language.ordinal = ?3""")
    Optional<Content> findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language);

    List<ContentDao> findProjectedByText_sku(UUID textIdentifier);

    Optional<ContentDao> findProjectedBySku(UUID sku);

    List<ContentDao> findAllProjectedBy();

    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2""")
    Optional<Content> findByOrdinalAndScript(Integer ordinal, Integer script);
}
