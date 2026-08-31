package com.saint.kris.service;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.repository.DefinitionPayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionPayloadService extends PayloadServiceFacade<DefinitionPayload, DefinitionPayloadDao> {
    private final DefinitionPayloadRepository repository;
    private final DefinitionTraitService traitService;

    public DefinitionPayloadService(AudioService audioService, DialectService dialectService, BaseService services,
                                    DefinitionPayloadRepository repository, DefinitionTraitService traitService) {
        super(repository, audioService, dialectService, services);
        this.traitService = traitService;
        this.repository = repository;
    }


    @Override
    public DefinitionPayload add(Content content, String value) {
        String checkSum = getChecksum(value);
        DefinitionPayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(DefinitionPayload.builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                        .checkSum(checkSum)
                .build()));

        return payload;
    }

    @Override
    public DefinitionPayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public DefinitionPayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        DefinitionPayload payload = fetchByContentAndValue(content,text).orElseThrow();
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
        payload.setLanguage(language);
        if(!payload.getDialects().contains(dialectEntity)){
            payload.getDialects().add(dialectEntity);
            payload = repository.save(payload);
        }

        traitService.add(row,payload, language, dialectEntity);
        return payload;
    }

    @Override
    public DefinitionPayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
