package com.saint.kris.repository;

import com.saint.kris.dao.WordPayloadDao;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordPayloadRepository extends PayloadRepositoryFacade<TranslationPayload, WordPayloadDao>,
        JpaRepository<TranslationPayload, UUID> {
}
