package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service

public class LanguageService extends WordService<Language, LanguageDao>{
    private final LanguageRepository repository;
    private final BaseService services;

    public LanguageService(WordRepository<Language, LanguageDao> repository, LanguageRepository repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }


    @Override
    public Language add(Integer ordinal, Integer script, String payload) {
        Language entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Language.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(entity,script, payload);
        return entity;
    }


    public Language update(Integer language, Integer script) {
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        languageEntity.getScripts().add(scriptEntity);
        return repository.save(languageEntity);
    }

}
