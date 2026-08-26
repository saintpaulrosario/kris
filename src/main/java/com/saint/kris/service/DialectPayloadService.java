package com.saint.kris.service;

import com.saint.kris.dao.DialectPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DialectPayload;
import com.saint.kris.repository.DialectPayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectPayloadService extends PayloadServiceFacade<DialectPayload, DialectPayloadDao> {
    private final DialectPayloadRepository repository;
    private final DialectTraitService traitService;

    public DialectPayloadService(BaseService services, DialectPayloadRepository repository, DialectTraitService traitService) {
        super(repository, null,null,null);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public DialectPayload add(Content content, String value) {
        DialectPayload payload = fetchByContentAndValue(content,value)
                .orElse(DialectPayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build());

        payload.getRows().addAll(content.getRows());
        payload = repository.save(payload);
        return payload;
    }

    @Override
    public DialectPayload update(Content content, String text, Integer dialect) {
        return null;
    }
}
