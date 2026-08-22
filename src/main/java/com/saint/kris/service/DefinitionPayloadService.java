package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.repository.DefinitionPayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionPayloadService extends PayloadServiceFacade<DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepository repository;
    private final DefinitionTraitService traitService;

    public DefinitionPayloadService(BaseService services, DefinitionPayloadRepository repository, DefinitionTraitService traitService) {
        super(repository, services);
        this.repository = repository;
        this.traitService = traitService;
    }


    @Override
    public DefinitionPayload add(Content content, String value) {
        DefinitionPayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(DefinitionPayload.builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }
}
