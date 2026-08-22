package com.saint.kris.service;

import com.saint.kris.dao.LanguagePayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.LanguagePayload;
import com.saint.kris.repository.LanguagePayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguagePayloadService extends PayloadServiceFacade<LanguagePayload, LanguagePayloadDao> {
    private final LanguagePayloadRepositoryFacade repository;
    private final LanguageTraitService traitService;
    public LanguagePayloadService(BaseService services, LanguagePayloadRepositoryFacade repository, LanguageTraitService traitService) {
        super(repository, services);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public LanguagePayload add(Content content, String value) {
        LanguagePayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(LanguagePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }
}
