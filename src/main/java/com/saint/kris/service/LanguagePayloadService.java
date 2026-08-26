package com.saint.kris.service;

import com.saint.kris.dao.LanguagePayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.LanguagePayload;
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
        LanguagePayload payload = fetchByContentAndValue(content,value).orElse(LanguagePayload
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
    public LanguagePayload update(Content content, String text, Integer dialect) {
        return null;
    }
}
