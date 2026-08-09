package com.saint.kris.repository;

import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TranslationPayloadRepository extends PayloadRepositoryFacade<TranslationPayload, TranslationPayloadDao> , JpaRepository<TranslationPayload, UUID> {

}
