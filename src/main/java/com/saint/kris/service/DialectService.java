package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DialectRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;


@Service
public class DialectService extends WordService<Dialect, DialectDao> {
    private final DialectRepository repository;
    private final BaseService services;

    public DialectService(WordRepository<Dialect, DialectDao> repository, DialectRepository repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }

    @Override
    public Dialect add(Integer ordinal, Integer script,String payload) {
        Dialect entity =  fetchEntity(ordinal).orElseGet(()-> repository.save(Dialect.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(entity,script, payload);
        return entity;
    }

    @Override
    public Dialect update(Integer dialect, Integer language) {
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        dialectEntity.getLanguages().add(languageEntity);
        return repository.save(dialectEntity);
    }
}
