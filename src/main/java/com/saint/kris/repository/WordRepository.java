package com.saint.kris.repository;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordRepository extends WordRepositoryFacade<Translation, TranslationDao>, JpaRepository<Translation, UUID> {
}
