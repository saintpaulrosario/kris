package com.saint.kris.repository;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LanguageRepository extends WordRepositoryFacade<Language, LanguageDao>, JpaRepository<Language, UUID> {
//    @Override
//    Optional<LanguageDao> findProjectedBySku(UUID sku);
}
