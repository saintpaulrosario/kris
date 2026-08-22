package com.saint.kris.service;

import com.saint.kris.dao.DialectPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DialectPayload;
import com.saint.kris.repository.DialectPayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectPayloadService extends PayloadServiceFacade<DialectPayload, DialectPayloadDao> {
    private final DialectPayloadRepositoryFacade repository;
    private final DialectTraitService traitService;

    public DialectPayloadService(BaseService services, DialectPayloadRepositoryFacade repository, DialectTraitService traitService) {
        super(repository, services);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public DialectPayload add(Content content, String value) {
        DialectPayload payload = fetchByContentAndValue(content,value)
                .orElseGet(()-> repository.save(DialectPayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }
}
