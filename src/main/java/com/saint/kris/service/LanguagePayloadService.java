package com.saint.kris.service;

import com.saint.kris.dao.LanguagePayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.LanguagePayload;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.repository.LanguagePayloadRepository;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class LanguagePayloadService extends PayloadService<LanguagePayload, LanguagePayloadDao>{
    private final LanguagePayloadRepository repository;
    private final LanguageTraitService traitService;
    public LanguagePayloadService(BaseService services, LanguagePayloadRepository repository, LanguageTraitService traitService) {
        super(repository, services);
        this.repository = repository;
        this.traitService = traitService;
    }

    @Override
    public LanguagePayload add(Content content, String value) {
        LanguagePayload payload = fetchByContentAndValue(content,value).orElseGet(()-> repository.save(LanguagePayload
                .builder()
                .ordinal(content.getOrdinal())
                .content(content)
                .value(value)
                .build()));
        traitService.add(payload);
        return payload;
    }
}
