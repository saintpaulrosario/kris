package com.saint.kris.repository;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LanguageRepository extends JpaRepository<Language, UUID> {
    Optional<Language> findByOrdinal(Integer ordinal);
    Collection<LanguageDao> findAllProjectedBy();
    Optional<Language> findBySku(UUID sku);

    Optional<LanguageDao> findProjectedByOrdinal(Integer ordinal);

    Optional<LanguageDao> findProjectedBySku(UUID sku);
}
