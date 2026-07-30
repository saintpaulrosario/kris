package com.saint.kris.repository;

import com.saint.kris.dao.WordTextDao;
import com.saint.kris.entity.WordText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordTextRepository extends TextRepositoryFacade<WordText, WordTextDao>, JpaRepository<WordText, UUID> {
}
