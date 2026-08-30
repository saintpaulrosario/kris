package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DialectRepository;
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
public class DialectService extends WordServiceFacade<Dialect, DialectDao> {
    private final DialectRepository repository;
    private final DialectTextService textService;
    private final BaseService services;

    public DialectService(DialectRepository repository, DialectTextService textService, BaseService services, ImageService imageService) {
        super(repository,imageService);
        this.repository = repository;
        this.textService = textService;
        this.services = services;
    }

    @Override
    public Optional<Dialect> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Dialect add(Integer row,Integer ordinal, Integer script,String payload) {
        Dialect entity =  fetchEntity(ordinal).orElse(Dialect.builder()
                        .ordinal(ordinal)
                .build());

        entity.getRows().add(row);
        entity = repository.save(entity);
        textService.add(entity,script, payload);
        return entity;
    }

    @Override
    public Dialect update(Integer dialect, Integer language) {
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();
        dialectEntity.getLanguages().add(languageEntity);
        return repository.save(dialectEntity);
    }

    public Page<DialectDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<DialectDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Dialect addType(Integer ordinal, Integer type) {
        return null;
    }

    @Override
    public Dialect definition(Integer ordinal, Integer definition) {
        return null;
    }

    @Override
    public Optional<DialectDao> fetchByTrait(UUID identifier) {
        return Optional.empty();
    }
}
