package com.saint.kris.repository;

import com.saint.kris.dao.TranslationTextDao;
import com.saint.kris.entity.TranslationText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TranslationTextRepositoryFacade extends TextRepositoryFacade<TranslationText, TranslationTextDao> {

    @Query("""
        select e from TranslationText e where e.ordinal = ?1 and e.script.ordinal = ?2""")
    Optional<TranslationText> findByOrdinalAndScript(Integer ordinal, Integer script);

}
