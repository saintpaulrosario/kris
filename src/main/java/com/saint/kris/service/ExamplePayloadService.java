package com.saint.kris.service;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ExamplePayloadService extends PayloadServiceFacade<ExamplePayload, ExamplePayloadDao> {
    private final ExamplePayloadRepository repository;
    private final ExampleTraitService traitService;
    private final AudioService audioService;

    public ExamplePayloadService(BaseService services, ExamplePayloadRepository repository,
                                 DialectService dialectService,
                                 ExampleTraitService traitService, AudioService audioService) {
        super(repository, audioService,dialectService,null);
        this.repository = repository;
        this.traitService = traitService;
        this.audioService = audioService;
    }

    @Override
    public ExamplePayload add(Content content, String value) {
        ExamplePayload payload = fetchByContentAndValue(content,value)
                .orElseGet(()-> repository.save(ExamplePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }

    @Override
    public ExamplePayload update(Content content, String text, Integer dialect) {
        ExamplePayload payload = fetchByContentAndValue(content,text).orElseThrow();
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
        if(!payload.getDialects().contains(dialectEntity)){
            payload.getDialects().add(dialectEntity);
            payload = repository.save(payload);
        }

        traitService.update(payload,dialectEntity);
        return payload;
    }
}
