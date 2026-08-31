package com.saint.kris.service;

import com.saint.kris.dao.DialectTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DialectTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectTraitService extends TraitServiceFacade<DialectTrait, DialectTraitDao> {
    private  final DialectTraitRepository repository;
    public DialectTraitService(DialectTraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }


    @Override
    public DialectTrait add(Integer row, Payload payload, Language language, Dialect dialect) {
        DialectTrait trait = fetchEntityByPayload(payload).orElseThrow();
        if (!trait.getDialect().equals(dialect)){
            trait.setDialect(dialect);
            trait = repository.save(trait);
        }
        return trait;
    }

    @Override
    public DialectTrait addType(Payload payload, Type type) {
        return null;
    }

}
