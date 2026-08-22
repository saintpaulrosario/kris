package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTraitDao;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.DefinitionTrait;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.DefinitionTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionTraitService extends TraitServiceFacade<DefinitionTrait, DefinitionTraitDao> {
    private final DefinitionTraitRepository repository;

    public DefinitionTraitService(DefinitionTraitRepository repository) {
        super(repository);
        this.repository = repository;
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
        if(!trait.getDialect().equals(dialect)){
            trait.setDialect(dialect);
            trait = repository.save(trait);
        }
        return trait;
    }

}
