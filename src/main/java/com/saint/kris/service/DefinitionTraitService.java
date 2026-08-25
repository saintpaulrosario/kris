package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionTraitRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
public class DefinitionTraitService extends TraitServiceFacade<DefinitionTrait, DefinitionTraitDao> {
    private final DefinitionTraitRepository repository;
    private final BaseService services;


    public DefinitionTraitService(DefinitionTraitRepository repository, BaseService services) {
        super(repository);
        this.repository = repository;
        this.services = services;
    }

    @Override
    public DefinitionTrait add(Payload payload) {
        DefinitionTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(DefinitionTrait.builder()
                .ordinal(payload.getOrdinal())
                .payload(payload)
                .build()));
        return trait;
    }

    @Override
    public DefinitionTrait update(Payload payload, Dialect dialect) {
        DefinitionTrait trait =  fetchEntityByPayload(payload).orElseThrow();
        if(!dialect.equals(trait.getDialect())){
            trait.setDialect(dialect);
            trait = repository.save(trait);
        }
        return trait;
    }

    public DefinitionTrait example(Integer definition, String value, Integer example,Integer script) {
        Definition definitionEntity = services.getDefinitionService().fetchEntity(definition).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        DefinitionText text = services.getDefinitionTextService().fetchByWordAndScript(definitionEntity,scriptEntity).orElseThrow();
        DefinitionContent content = services.getDefinitionContentService().fetchByText(text).orElseThrow();
        DefinitionPayload payload = services.getDefinitionPayloadService().fetchByContentAndValue(content,value).orElseThrow();

        DefinitionTrait trait = fetchEntityByPayload(payload).orElseThrow();

        Example exampleEntity = services.getExampleService().fetchEntity(example).orElseThrow();

        exampleEntity.getDefinitions().add(trait);
        if(!trait.getExamples().contains(exampleEntity)){
            trait.getExamples().add(exampleEntity);
            trait = repository.save(trait);
        }

        if(exampleEntity.getDefinitions().add(trait)){
            exampleEntity.getDefinitions().add(trait);
            exampleEntity = services.getExampleService().update(exampleEntity);
        }
        return trait;
    }

}
