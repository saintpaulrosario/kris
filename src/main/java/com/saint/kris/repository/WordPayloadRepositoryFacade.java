package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;

import java.util.Collection;

public interface WordPayloadRepositoryFacade extends PayloadRepositoryFacade<Payload, PayloadDao> {

    Collection<TranslationPayload> findAllByContent(TranslationContent content);
}
