package com.saint.kris.repository;

import com.saint.kris.dao.TranslationTextDao;
import com.saint.kris.entity.TranslationText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface WordTextRepository extends TextRepositoryFacade<TranslationText, TranslationTextDao>, JpaRepository<TranslationText, UUID> {

    @Query("""
        select e from TranslationText e where e.ordinal = ?1 and e.script.ordinal = ?2""")
    Optional<TranslationText> findByOrdinalAndScript(Integer ordinal, Integer script);

}
