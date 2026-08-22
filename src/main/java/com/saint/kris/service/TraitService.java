package com.saint.kris.service;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Trait;
import com.saint.kris.repository.TraitRepository;
import com.saint.kris.repository.facade.TraitRepositoryFacade;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TraitService extends TraitServiceFacade<Trait, TraitDao> {
    private final TraitRepository repository;

    public TraitService(TraitRepository repository) {
        super(repository);
        this.repository = repository;
    }


    @Override
    public Trait add(Payload payload) {
        return null;
    }

    @Override
    public Trait update(Integer ordinal, Integer definition, Integer script, String value, Integer dialect) {
        return null;
    }
}
