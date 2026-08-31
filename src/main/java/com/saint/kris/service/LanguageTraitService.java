package com.saint.kris.service;

import com.saint.kris.dao.LanguageTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguageTraitService extends TraitServiceFacade<LanguageTrait, LanguageTraitDao> {
    private final LanguageTraitRepository repository;
    public LanguageTraitService(LanguageTraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }


    @Override
    public LanguageTrait add(Integer row, Payload payload, Language language, Dialect dialect) {
        return null;
    }

    @Override
    public LanguageTrait addType(Payload payload, Type type) {
        return null;
    }

}
