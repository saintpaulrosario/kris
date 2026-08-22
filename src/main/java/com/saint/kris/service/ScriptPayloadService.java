package com.saint.kris.service;

import com.saint.kris.dao.ScriptPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.ScriptPayload;
import com.saint.kris.repository.ScriptPayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ScriptPayloadService extends PayloadServiceFacade<ScriptPayload, ScriptPayloadDao> {
    private final ScriptPayloadRepositoryFacade repository;
    private final ScriptTraitService traitService;


    public ScriptPayloadService(BaseService services, ScriptPayloadRepositoryFacade repository, ScriptTraitService traitService) {
        super(repository, services);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public ScriptPayload add(Content content, String value) {
        ScriptPayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(ScriptPayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }
}
