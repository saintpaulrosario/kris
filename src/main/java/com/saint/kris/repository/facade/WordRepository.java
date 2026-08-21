package com.saint.kris.repository.facade;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Word;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface WordRepository<E,D> extends JpaRepository<E,UUID> {
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedBySku(Integer sku);
    Optional<E> findBySku(UUID sku);
    Optional<E> findByOrdinal(Integer ordinal);
    Page<D> findAllProjectedBy(Pageable pageable);

    Page<E> findAll(Specification<E> specification, Pageable pageable);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Page<D> findAllProjectedByTexts_Script_SkuIn(
            Pageable pageable,
            List<UUID> scripts
    );

    @Query("""
    SELECT DISTINCT t
    FROM Translation t
    JOIN t.texts tx
    JOIN tx.contents c
    WHERE EXISTS (
        SELECT 1
        FROM Language lang
        JOIN lang.texts ltx
        JOIN ltx.contents lc
        WHERE ltx = tx
          AND lc = c
    )
""")
    Page<TranslationDao> findAllWithLanguageContents(Pageable pageable);
    Page<D> findDistinctProjectedByTexts_Contents_LanguagesIsNotEmpty(Pageable pageable);

    Page<D> findAllProjectedBySkuInAndTexts_Script_SkuIn(Pageable pageable, List<UUID> skus, List<UUID> scripts);

    Page<D> findAllProjectedBySkuIn(Pageable pageable, List<UUID> skus);
}
