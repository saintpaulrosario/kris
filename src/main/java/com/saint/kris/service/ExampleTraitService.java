package com.saint.kris.service;

import com.saint.kris.dao.ExampleTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleTraitService extends TraitServiceFacade<ExampleTrait, ExampleTraitDao> {
    private final ExampleTraitRepository repository;

    public ExampleTraitService(ExampleTraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }


    @Override
    public ExampleTrait add(Integer row,Payload payload, Language language, Dialect dialect) {
        ExampleTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(ExampleTrait.builder()
                .ordinal(payload.getOrdinal())
                .dialect(dialect)
                .payload(payload)
                .language(language)
                .row(row)
                .build()));
        return trait;
    }

    @Override
    public ExampleTrait addType(Payload payload, Type type) {
        return null;
    }

}
