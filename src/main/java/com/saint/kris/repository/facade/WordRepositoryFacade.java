package com.saint.kris.repository.facade;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.entity.Word;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface WordRepositoryFacade<E extends Word,D extends WordDao> extends JpaRepository<E,UUID> {
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedBySku(Integer sku);
    Optional<E> findBySku(UUID sku);
    Optional<E> findByOrdinal(Integer ordinal);
    Page<D> findAllProjectedBy(Pageable pageable);

    Page<E> findAll(Specification<E> specification, Pageable pageable);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Page<D> findAllProjectedByTexts_Contents_LanguagesNotEmptyAndTextsScript_SkuIn(
            List<UUID> scripts,
            Pageable pageable

    );

    Page<D> findByTexts_Script_SkuInAndTexts_Contents_LanguagesNotNull(Collection<UUID> skus, Pageable pageable);

    Page<D> findAllProjectedByTexts_Script_SkuInAndTexts_Contents_LanguagesNotEmpty(Collection<UUID> skus,Pageable pageable);

    Page<D> findAllProjectedByTexts_Contents_LanguagesNotEmptyAndTexts_Script_SkuIn(Collection<UUID> skus, Collection<UUID> scripts, Pageable pageable);
    Page<D> findAllProjectedByTexts_Contents_LanguagesNotEmptyAndSkuIn(Collection<UUID> skus, Pageable pageable);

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

    Page<D> findAllProjectedByTexts_Contents_LanguagesNotEmpty(Pageable pageable);
}
