package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class TranslationService extends WordServiceFacade<Translation, TranslationDao> {
    private final TranslationRepository repository;
    private final TranslationTextService textService;
    private final BaseService services;

    public TranslationService(ImageService imageService, TranslationRepository repository, TranslationTextService textService, BaseService services) {
        super(repository, imageService);
        this.repository = repository;
        this.textService = textService;
        this.services = services;
    }


    @Override
    public Optional<Translation> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Translation add(Integer row, Integer ordinal, Integer script, String payload) {
        Translation entity = fetchEntity(ordinal).orElse(Translation.builder()
                .ordinal(ordinal).build());

        entity.getRows().add(row);
        entity = repository.save(entity);
        textService.add(entity,script,payload);
        return entity;
    }

    @Override
    public Translation update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Translation addImage(Integer ordinal, Integer imageOrdinal) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Image image = getImageService().fetchEntity(imageOrdinal).orElseThrow();

        if(!translation.getImages().contains(image)){
            translation.getImages().add(image);
            translation = repository.save(translation);
        }

        return translation;
    }

    @Override
    public Translation addType(Integer ordinal, Integer type) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Type typeEntity = services.getTypeService().fetchEntity(type).orElseThrow();
        translation.getTypes().add(typeEntity);
        return repository.save(translation);
    }

//    @Override
//    public Translation example(Integer ordinal, Integer example) {
//        Translation translation = fetchEntity(ordinal).orElseThrow();
//        Example exampleEntity  = services.getExampleService().fetchEntity(example).orElseThrow();
//        return repository.save(translation);
//    }

    public Translation definition(Integer ordinal, Integer definition) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Definition definitionEntity = services.getDefinitionService().fetchEntity(definition).orElseThrow();

        services.getDefinitionService().update(definitionEntity,translation);

        translation.setDefinition(definitionEntity);
        translation = repository.save(translation);
        return translation;
    }

    @Override
    public Optional<TranslationDao> fetchByTrait(UUID identifier) {
        Trait trait = services.getTraitService().fetchEntity(identifier).orElseThrow();
        UUID sku = trait.getPayload().getContent().getText().getWord().getSku();
        return fetch(sku);
    }

}
