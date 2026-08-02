package com.saint.kris.repository;

import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface WordPayloadRepository extends PayloadRepositoryFacade<TranslationPayload, TranslationPayloadDao>,
        JpaRepository<TranslationPayload, UUID> {

    @Query("select t from TranslationPayload t left join t.contents contents where contents in :contents")
    Collection<TranslationPayload> findByContentsIn(@Param("contents") Collection<TranslationContent> contents);

    Optional<TranslationPayload> findByValueAndContents(String value, Collection<TranslationContent> contents);
}
