package com.saint.kris.repository;

import com.saint.kris.dao.WordTextDao;
import com.saint.kris.entity.WordText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface WordTextRepository extends TextRepositoryFacade<WordText, WordTextDao>, JpaRepository<WordText, UUID> {

    @Query("""
        select e from WordText e where e.ordinal = ?1 and e.script.ordinal = ?2""")
    Optional<WordText> findByOrdinalAndScript(Integer ordinal, Integer script);

}
