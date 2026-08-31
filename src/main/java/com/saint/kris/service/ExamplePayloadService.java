package com.saint.kris.service;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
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
        String checkSum = getChecksum(value);
        ExamplePayload payload = fetchByContentAndValue(content,value)
                .orElseGet(()-> repository.save(ExamplePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                        .checkSum(checkSum)
                .build()));

        return payload;
    }

    @Override
    public ExamplePayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public ExamplePayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        ExamplePayload payload = fetchByContentAndValue(content,text).orElseThrow();
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
        payload.setLanguage(language);
        if(!payload.getDialects().contains(dialectEntity)){
            payload.getDialects().add(dialectEntity);
            payload = repository.save(payload);
        }

        traitService.add(row,payload, language,dialectEntity);
        return payload;
    }

    @Override
    public ExamplePayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }
}
