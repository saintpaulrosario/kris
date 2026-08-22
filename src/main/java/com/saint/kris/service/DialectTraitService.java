package com.saint.kris.service;

import com.saint.kris.dao.DialectTraitDao;
import com.saint.kris.entity.DialectTrait;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.DialectTraitRepositoryFacade;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectTraitService extends TraitServiceFacade<DialectTrait, DialectTraitDao> {
    private  final DialectTraitRepositoryFacade repository;
    public DialectTraitService(DialectTraitRepositoryFacade repository) {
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
    public DialectTrait update(Integer ordinal, Integer definition, Integer script, String value, Integer dialect) {
        return null;
    }
}
