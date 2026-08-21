package com.saint.kris.repository.facade;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.TranslationDao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WordRepositoryFacade<E,D> {
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedBySku(Integer sku);
    Optional<E> findBySku(UUID sku);
    Optional<E> findByOrdinal(Integer ordinal);
    Page<D> findAllProjectedBy(Pageable pageable);
    //Page<WordDetailDao> getAllProjectedBy(Pageable pageable);


    Page<E> findAll(Specification<E> specification, Pageable pageable);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Page<D> findAllProjectedByTexts_Script_SkuIn(
            Pageable pageable,
            List<UUID> scripts
    );

    Page<D> findAllProjectedByTexts_Contents_LanguagesIsNotEmpty(Pageable pageable);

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
