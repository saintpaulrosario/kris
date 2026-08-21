package com.saint.kris.service;

import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationPayloadRepository;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TranslationPayloadService extends PayloadService<TranslationPayload, TranslationPayloadDao> {
    private final TranslationPayloadRepository repository;
    private final TranslationTraitService traitService;
    private final BaseService services;

    public TranslationPayloadService(PayloadRepository<TranslationPayload, TranslationPayloadDao> repository, BaseService services, TranslationPayloadRepository repository1, TranslationTraitService traitService, BaseService services1) {
        super(repository, services);
        this.repository = repository1;
        this.traitService = traitService;
        this.services = services1;
    }


    @Override
    public TranslationPayload add(Content content, String value) {

        TranslationPayload payload = fetchByContentAndValue(content,value).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .content(content)
                        .value(value)
                .build());
        traitService.add(payload);
        payload = repository.save(payload);
        return payload;
    }

    @Override
    public TranslationPayload update(
            Content content,
            String text,
            Integer dialect) {

        TranslationPayload payload = fetchByContentAndValue(content,text).orElseThrow();
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        if (!payload.getDialects().contains(dialectEntity)) {
            payload.getDialects().add(dialectEntity);
            payload = repository.save(payload);
        }
        traitService.add(payload);
        return payload;
    }


    @Override
    public TranslationPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        TranslationPayload entity = fetchByOrdinalAndDialect(ordinal,dialectEntity).orElseThrow();
        Sound soundEntity =  services.getSoundService().fetchEntity(sound).orElseThrow();
        if(!entity.getSounds().contains(soundEntity)){
            entity.getSounds().add(soundEntity);
            entity = repository.save(entity);
        }

        return entity;
    }

}
