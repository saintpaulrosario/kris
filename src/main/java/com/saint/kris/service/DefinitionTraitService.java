package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionTraitService extends TraitServiceFacade<DefinitionTrait, DefinitionTraitDao> {
    private final DefinitionTraitRepository repository;



    public DefinitionTraitService(DefinitionTraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }


    @Override
    public DefinitionTrait add(Integer row,Payload payload, Language language, Dialect dialect) {
        DefinitionTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(DefinitionTrait.builder()
                .ordinal(payload.getOrdinal())
                .dialect(dialect)
                .payload(payload)
                .language(language)
                .row(row)
                .build()));
        return trait;
    }

    @Override
    public DefinitionTrait addType(Payload payload, Type type) {
        return null;
    }

}
