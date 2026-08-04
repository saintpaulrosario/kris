package com.saint.kris.repository;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TranslationRepository extends WordRepositoryFacade<Translation, TranslationDao>, JpaRepository<Translation, UUID> {
    Optional<TranslationDao> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Optional<TranslationDao> findProjectedBySkuAndType(UUID sku, String type);

    Optional<Translation> findBySkuAndType(UUID sku, String type);

    Page<TranslationDao> findAllProjectedByType(Pageable pageable, String type);
}
