package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.TranslationText;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface WordContentRepositoryFacade extends ContentRepositoryFacade<Content, ContentDao> {

    @Override
    @Query("select t from TranslationContent t where t.ordinal = :ordinal and t.text.script.ordinal = :script")
    Optional<Content> findByOrdinalAndText_ScriptOrdinal(@Param("ordinal") Integer ordinal, @Param("script") Integer script);

    Optional<Content> findByText(TranslationText text);
}
