package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface WordPayloadRepository extends PayloadRepositoryFacade<Content,Payload, PayloadDao>,
        JpaRepository<TranslationPayload, UUID> {

    Collection<TranslationPayload> findAllByContent(TranslationContent content);
}
