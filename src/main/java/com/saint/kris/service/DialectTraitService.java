package com.saint.kris.service;

import com.saint.kris.dao.DialectTraitDao;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.DialectTrait;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.DialectTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectTraitService extends TraitServiceFacade<DialectTrait, DialectTraitDao> {
    private  final DialectTraitRepository repository;
    public DialectTraitService(DialectTraitRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public DialectTrait add(Payload payload) {
        DialectTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(DialectTrait.builder()
                .ordinal(payload.getOrdinal())
                .payload(payload)
                .build()));
        return trait;
    }

    @Override
    public DialectTrait update(Payload payload, Dialect dialect) {
        DialectTrait trait = fetchEntityByPayload(payload).orElseThrow();
        if (!trait.getDialect().equals(dialect)){
            trait.setDialect(dialect);
            trait = repository.save(trait);
        }
        return trait;
    }
}
