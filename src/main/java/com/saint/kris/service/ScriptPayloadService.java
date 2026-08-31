package com.saint.kris.service;

import com.saint.kris.dao.ScriptPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Language;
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
        String checkSum = getChecksum(value);
        ScriptPayload payload = fetchByContentAndValue(content,value).orElseGet(()->repository.save(ScriptPayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                        .checkSum(checkSum)
                .value(value)
                .build()));

        return payload;
    }

    @Override
    public ScriptPayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public ScriptPayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        return null;
    }

    @Override
    public ScriptPayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
