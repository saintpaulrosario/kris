package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

@Service

public class LanguageService extends WordServiceFacade<Language, LanguageDao> {
    private final LanguageRepository repository;
    private final LanguageTextService textService;
    private final BaseService services;

    public LanguageService(
                            ImageService imageService,
                           LanguageRepository repository, LanguageTextService textService, BaseService services) {
        super(repository,imageService);
        this.repository = repository;
        this.textService = textService;
        this.services = services;
    }


    @Override
    public Language add(Integer row, Integer ordinal, Integer script, String payload) {
        Language entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Language.builder()
                        .ordinal(ordinal)
                .build()));
        textService.add(entity,script, payload);
        return entity;
    }


    public Language update(Integer language, Integer script) {
        Language languageEntity = fetchEntity(language).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        languageEntity.getScripts().add(scriptEntity);
        return repository.save(languageEntity);
    }

}
