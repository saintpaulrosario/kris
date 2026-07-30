package com.saint.kris.repository;

import com.saint.kris.dao.WordContentDao;
import com.saint.kris.entity.Word;
import com.saint.kris.entity.WordContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.ContentFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface WordContentRepository extends
        ContentRepositoryFacade<WordContent, WordContentDao>, JpaRepository<WordContent, UUID> {
}
