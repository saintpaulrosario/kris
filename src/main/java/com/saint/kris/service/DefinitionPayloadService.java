package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.repository.DefinitionPayloadRepositoryFacade;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service

public class DefinitionPayloadService extends PayloadServiceFacade<DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepositoryFacade repository;

    public DefinitionPayloadService(PayloadRepositoryFacade<DefinitionPayload, DefinitionPayloadDao> repository, BaseService services, DefinitionPayloadRepositoryFacade repository1) {
        super(repository, services);
        this.repository = repository1;
    }


    @Override
    public DefinitionPayload add(Content content, String value) {
        DefinitionPayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(DefinitionPayload.builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));

        return payload;
    }
}
