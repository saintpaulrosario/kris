package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.PayloadRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface WordPayloadRepository extends PayloadRepository<Payload, PayloadDao>{

    Collection<TranslationPayload> findAllByContent(TranslationContent content);
}
