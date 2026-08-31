package com.saint.kris.service;

import com.saint.kris.dao.DialectPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DialectPayload;
import com.saint.kris.entity.Language;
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
        String checkSum = getChecksum(value);
        DialectPayload payload = fetchByContentAndValue(content,value)
                .orElseGet(()-> repository.save(DialectPayload
                .builder()
                .ordinal(content.getOrdinal())
                                .checkSum(checkSum)
                .content(content)
                .value(value)
                .build()));

        return payload;
    }

    @Override
    public DialectPayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public DialectPayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        return null;
    }

    @Override
    public DialectPayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
