package com.saint.kris.service;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TraitRepository;
import com.saint.kris.repository.facade.TraitRepositoryFacade;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TraitService extends TraitServiceFacade<Trait, TraitDao> {
    private final TraitRepository repository;

    public TraitService(TraitRepository repository) {
        super(repository,null);
        this.repository = repository;
    }

    @Override
    public Trait add(Integer row, Payload payload, Language language, Dialect dialect) {
        return null;
    }

    @Override
    public Trait addType(Payload payload, Type type) {
        return null;
    }

}
