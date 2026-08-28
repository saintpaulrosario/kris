package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionTraitRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
public class DefinitionTraitService extends TraitServiceFacade<DefinitionTrait, DefinitionTraitDao> {
    private final DefinitionTraitRepository repository;
    private final BaseService services;


    public DefinitionTraitService(DefinitionTraitRepository repository, BaseService services) {
        super(repository);
        this.repository = repository;
        this.services = services;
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

}
