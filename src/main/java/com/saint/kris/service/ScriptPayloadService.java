package com.saint.kris.service;

import com.saint.kris.dao.ScriptPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.ScriptPayload;
import com.saint.kris.repository.ScriptPayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ScriptPayloadService extends PayloadServiceFacade<ScriptPayload, ScriptPayloadDao> {
    private final ScriptPayloadRepository repository;
    private final ScriptTraitService traitService;

    public ScriptPayloadService(ScriptPayloadRepository repository, ScriptTraitService traitService) {
        super(repository,null,null,null);
        this.repository = repository;
        this.traitService = traitService;
    }


    @Override
    public ScriptPayload add(Content content, String value) {
        ScriptPayload payload = fetchByContentAndValue(content,value).orElse(ScriptPayload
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
    public ScriptPayload update(Content content, String text, Integer dialect) {
        return null;
    }
}
