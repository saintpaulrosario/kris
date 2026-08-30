package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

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
    public Optional<Language> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Language add(Integer row, Integer ordinal, Integer script, String payload) {
        Language entity = fetchEntity(ordinal).orElse(Language.builder()
                        .ordinal(ordinal)
                .build());

        entity.getRows().add(row);
        entity = repository.save(entity);
        textService.add(entity,script, payload);
        return entity;
    }


    public Language update(Integer language, Integer script) {
        Language languageEntity = fetchEntity(language).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        languageEntity.getScripts().add(scriptEntity);
        return repository.save(languageEntity);
    }

    public Page<LanguageDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<LanguageDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Language addType(Integer ordinal, Integer type) {
        return null;
    }

    @Override
    public Language definition(Integer ordinal, Integer definition) {
        return null;
    }

    @Override
    public Optional<LanguageDao> fetchByTrait(UUID identifier) {
        return Optional.empty();
    }

}
