package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefinitionService extends WordServiceFacade<Definition, DefinitionDao> {

    private final DefinitionRepository repository;
    private final DefinitionTextService textService;
    private final BaseService services;

    public DefinitionService(DefinitionRepository repository,
                             ImageService imageService,
                             DefinitionTextService textService, ExampleService exampleService, BaseService services) {
        super(repository,imageService);
        this.repository = repository;
        this.textService = textService;
        this.services = services;
    }


    @Override
    public Optional<Definition> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Definition add(Integer row, Integer ordinal, Integer script, String payload) {
        Definition definition = fetchEntity(ordinal).orElse(Definition
                .builder()
                        .ordinal(ordinal)
                .build());
        definition.getRows().add(row);
        definition = repository.save(definition);
         textService.add(definition,script,payload);
        return definition;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Definition addType(Integer ordinal, Integer type) {
        return null;
    }

    @Override
    public Definition definition(Integer ordinal, Integer definition) {
        throw new RuntimeException("operation not allowed");
    }

    @Override
    public Optional<DefinitionDao> fetchByTrait(UUID identifier) {
        Trait trait = services.getTraitService().fetchEntity(identifier).orElseThrow();
        UUID sku = trait.getPayload().getContent().getText().getWord().getSku();
        return  fetch(sku);
    }

    public Definition update(Definition definitionEntity, Translation translation) {

        if(!translation.equals(definitionEntity.getTranslation())){
            definitionEntity.setTranslation(translation);
            definitionEntity = repository.save(definitionEntity);
        }
        return definitionEntity;
    }


    public DefinitionDao fetchByTranslationTrait(UUID traitSku) {
        TranslationTrait trait = services.getTranslationTraitService()
                .fetchEntity(traitSku).orElseThrow();
        Payload payload = trait.getPayload();
        Word translation =  payload.getContent().getText().getWord();
        return repository.findProjectedByTranslation(translation);
    }

    public Definition translation(Integer definition, Integer translation) {
        Definition entity = fetchEntity(definition).orElseThrow();
        Translation translationEntity = services.getTranslationService().fetchEntity(translation).orElseThrow();
        entity.setTranslation(translationEntity);
        return repository.save(entity);
    }

}
