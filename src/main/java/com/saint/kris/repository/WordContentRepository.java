package com.saint.kris.repository;

import com.saint.kris.dao.TranslationContentDao;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationText;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WordContentRepository extends
        ContentRepositoryFacade<TranslationContent, TranslationContentDao>, JpaRepository<TranslationContent, UUID> {

    @Override
    @Query("select t from TranslationContent t where t.ordinal = :ordinal and t.text.script.ordinal = :script")
    Optional<TranslationContent> findByOrdinalAndText_ScriptOrdinal(@Param("ordinal") Integer ordinal, @Param("script") Integer script);

    Optional<TranslationContent> findByText(TranslationText text);

    Collection<TranslationContentDao> findAllByText_SkuAndLanguages_skuIn(UUID sku, List<UUID> languages);

}
