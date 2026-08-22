package com.saint.kris.service;

import com.saint.kris.dao.LanguageTraitDao;
import com.saint.kris.entity.LanguageTrait;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.LanguageTraitRepositoryFacade;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguageTraitService extends TraitServiceFacade<LanguageTrait, LanguageTraitDao> {
    private final LanguageTraitRepositoryFacade repository;
    public LanguageTraitService(LanguageTraitRepositoryFacade repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public LanguageTrait add(Payload payload) {
        LanguageTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(LanguageTrait.builder()
                .ordinal(payload.getOrdinal())
                .payload(payload)
                .build()));

        return trait;
    }

    @Override
    public LanguageTrait update(Integer ordinal, Integer definition, Integer script, String value, Integer dialect) {
        return null;
    }
}
