package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);

    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2 and c.language.ordinal = ?3 and c.type = ?4""")
    Optional<Content> findByOrdinalScriptLanguageAndType(Integer ordinal, Integer script, Integer language,String type);

    List<ContentDao> findProjectedByText_sku(UUID textIdentifier);

    Optional<ContentDao> findProjectedBySku(UUID sku);

    List<ContentDao> findAllProjectedBy();

    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2 and  c.type = ?3""")
    Optional<Content> findByOrdinalAndScriptAndType(Integer ordinal, Integer script, String type);

    Optional<ContentDao> findProjectedByOrdinal(Integer ordinal);

    Optional<Content> findBySkuAndType(UUID sku, String word);

    Optional<Content> findByOrdinalAndType(Integer ordinal, String word);

    Optional<ContentDao> findProjectedBySkuAndType(UUID sku, String word);

    Optional<ContentDao> findProjectedByOrdinalAndType(Integer ordinal, String word);

    Page<ContentDao> findAllProjectedByType(Pageable pageable, String type);

    @Query("select c from Content c where c.ordinal= ?1 and c.text = ?2 and c.language = ?3")
    Optional<Content> fetchByOrdinalTextAndLanguage(Integer ordinal, Text text, Word language);

}
