package com.saint.kris.service;

import com.saint.kris.dao.LanguagePayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.LanguagePayload;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.LanguagePayloadRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguagePayloadService extends PayloadServiceFacade<LanguagePayload, LanguagePayloadDao> {
    private final LanguagePayloadRepository repository;
    private final LanguageTraitService traitService;
    public LanguagePayloadService(LanguagePayloadRepository repository, LanguageTraitService traitService) {
        super(repository, null,null,null);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public LanguagePayload add(Content content, String value) {
        String checkSum = getChecksum(value);
        LanguagePayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(LanguagePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                        .checkSum(checkSum)
                .value(value)
                .build()));

        return payload;
    }

    @Override
    public LanguagePayload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public LanguagePayload update(Integer row, Content content, String text, Language language, Integer dialect) {
        return null;
    }

    @Override
    public LanguagePayload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
