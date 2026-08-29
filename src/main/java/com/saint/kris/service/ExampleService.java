package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;


@Service
public class ExampleService extends WordServiceFacade<Example,ExampleDao> {
    private final ExampleRepository repository;
    private final ExampleTextService textService;
    private final DefinitionTraitService definitionTraitService;

    public ExampleService(ImageService imageService, ExampleRepository repository, ExampleTextService textService, DefinitionTraitService definitionTraitService) {
        super(repository, imageService);
        this.repository = repository;
        this.textService = textService;
        this.definitionTraitService = definitionTraitService;
    }


    @Override
    public Optional<Example> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Example add(Integer row, Integer ordinal, Integer script, String payload) {
        Example example = fetchEntity(ordinal).orElse(Example.builder()
                        .ordinal(ordinal)
                .build());
        example.getRows().add(row);
        example = repository.save(example);
        textService.add(example,script,payload);
        return example;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Example addType(Integer ordinal, Integer type) {
        return null;
    }

    @Override
    public Example definition(Integer ordinal, Integer definition) {
        return null;
    }

    public ExampleDao fetchByDefinitionTrait(UUID traitSku) {
        DefinitionTrait trait = definitionTraitService
                .fetchEntity(traitSku).orElseThrow();
        Payload payload = trait.getPayload();
        Word translation =  payload.getContent().getText().getWord();
        return repository.findProjectedByDefinition(translation);
    }
}
