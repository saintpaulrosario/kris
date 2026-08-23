package com.saint.kris.service;

import com.saint.kris.dao.ExampleTraitDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.ExampleTrait;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.TranslationTrait;
import com.saint.kris.repository.ExampleTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleTraitService extends TraitServiceFacade<ExampleTrait, ExampleTraitDao> {
    private final ExampleTraitRepository repository;

    public ExampleTraitService(ExampleTraitRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public ExampleTrait add(Payload payload) {
        ExampleTrait trait = fetchEntityByPayload(payload)
                .orElseGet(()-> repository.save(ExampleTrait.builder()
                .ordinal(payload.getOrdinal())
                .payload(payload)
                .build()));
        return trait;
    }

    @Override
    public ExampleTrait update(Payload payload, Dialect dialect) {
        return null;
    }


}
