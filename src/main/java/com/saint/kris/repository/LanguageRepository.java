package com.saint.kris.repository;

import com.saint.kris.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language, Long> {
    Optional<Language> findByOrdinal(Integer ordinal);

    LanguageRepository sku(String sku);
}
