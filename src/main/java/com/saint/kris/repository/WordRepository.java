package com.saint.kris.repository;

import com.saint.kris.dao.WordDao;
import com.saint.kris.dao.detail.WordDetailDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordRepository extends WordRepositoryFacade<Word, WordDao>, JpaRepository<Word, UUID> {

    Page<WordDetailDao> getAllProjectedBy(Pageable pageable);
}
