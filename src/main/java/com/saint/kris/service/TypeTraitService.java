package com.saint.kris.service;

import com.saint.kris.dao.TypeTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TypeTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TypeTraitService extends TraitServiceFacade<TypeTrait, TypeTraitDao> {
    private final TypeTraitRepository repository;
    public TypeTraitService(TypeTraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }

    @Override
    public TypeTrait add(Integer row, Payload payload, Language language, Dialect dialect) {
        TypeTrait trait = fetchEntityByPayload(payload).
                orElseGet(()-> repository.save(TypeTrait.builder()
                .ordinal(payload.getOrdinal())
                .dialect(dialect)
                .payload(payload)
                .language(language)
                .row(row)
                .build()));
        return trait;
    }

    @Override
    public TypeTrait addType(Payload payload, Type type) {
        return null;
    }
}
