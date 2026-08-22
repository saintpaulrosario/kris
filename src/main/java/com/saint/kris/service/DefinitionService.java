package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.Example;
import com.saint.kris.repository.DefinitionRepositoryFacade;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionService extends WordServiceFacade<Definition, DefinitionDao> {
    private final DefinitionRepositoryFacade repository;
    private final DefinitionTextService textService;
    private final BaseService services;

    public DefinitionService(WordRepositoryFacade<Definition, DefinitionDao> repository, DefinitionRepositoryFacade repository1, DefinitionTextService textService, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.textService = textService;
        this.services = services;
    }


    @Override
    public Definition add(Integer ordinal, Integer script, String payload) {
        Definition definition = fetchEntity(ordinal).orElseGet(()-> repository.save(Definition
                .builder()
                        .ordinal(ordinal)
                .build()));
         textService.add(definition,script,payload);
        return definition;
    }

    public Definition addExample(Integer definitionOrdinal, Integer exampleOrdinal) {
        Definition entity = fetchEntity(definitionOrdinal).orElseThrow();
        Example exampleEntity = services.getExampleService().fetchEntity(exampleOrdinal).orElseThrow();

        if(entity.getExamples().contains(exampleEntity)){
            entity.getExamples().add(exampleEntity);
            entity = repository.save(entity);
        }
        return entity;
    }
}
