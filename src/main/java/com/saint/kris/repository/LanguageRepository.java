package com.saint.kris.repository;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.repository.facade.WordRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LanguageRepository extends WordRepository<Language, LanguageDao>{
//    @Override
//    Optional<LanguageDao> findProjectedBySku(UUID sku);
}
