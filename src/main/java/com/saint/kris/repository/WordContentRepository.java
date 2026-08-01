package com.saint.kris.repository;

import com.saint.kris.dao.TranslationContentDao;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordContentRepository extends
        ContentRepositoryFacade<TranslationContent, TranslationContentDao>, JpaRepository<TranslationContent, UUID> {
}
