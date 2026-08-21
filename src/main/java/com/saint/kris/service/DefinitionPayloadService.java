package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.repository.DefinitionPayloadRepository;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service

public class DefinitionPayloadService extends PayloadService<DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepository repository;

    public DefinitionPayloadService(PayloadRepository<DefinitionPayload, DefinitionPayloadDao> repository, BaseService services, DefinitionPayloadRepository repository1) {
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
