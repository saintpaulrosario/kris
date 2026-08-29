package com.saint.kris.repository;

import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.lang.NonNull;

import java.util.List;

public interface TranslationPayloadRepository extends PayloadRepositoryFacade<TranslationPayload, TranslationPayloadDao> {


}
