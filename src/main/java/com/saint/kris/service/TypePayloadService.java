package com.saint.kris.service;

import com.saint.kris.dao.TypePayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TypePayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TypePayloadService extends PayloadServiceFacade<TypePayload, TypePayloadDao> {
    private final TypePayloadRepository repository;
    private final TypeTraitService traitService;
    public TypePayloadService(AudioService audioService,
                              DialectService dialectService,
                              BaseService services, TypePayloadRepository repository, TypeTraitService traitService) {
        super(repository, audioService, dialectService, services);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public TypePayload add(Content content, String value) {
        String checkSum = getChecksum(value);
        TypePayload payload = fetchByContentAndValue(content,value)
                .orElseGet(()->repository.save(TypePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .checkSum(checkSum)
                .value(value)
                .build()));

        return payload;
    }

    @Override
    public TypePayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public TypePayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        TypePayload payload = fetchByContentAndValue(content,text).orElseThrow();
        payload.setLanguage(language);
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
        if (!payload.getDialects().contains(dialectEntity)) {
            payload.getDialects().add(dialectEntity);
            payload.getRows().add(row);
        }
        payload = repository.save(payload);
        traitService.add(row,payload, language,dialectEntity);
        return payload;
    }

    @Override
    public TypePayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
