package com.saint.kris.service;

import com.saint.kris.dao.ExampleTraitDao;
import com.saint.kris.entity.ExampleTrait;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.ExampleTraitRepositoryFacade;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleTraitService extends TraitServiceFacade<ExampleTrait, ExampleTraitDao> {
    private final ExampleTraitRepositoryFacade repository;

    public ExampleTraitService(ExampleTraitRepositoryFacade repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public ExampleTrait add(Payload payload) {
        return null;
    }

    @Override
    public ExampleTrait update(Integer ordinal, Integer definition, Integer script, String value, Integer dialect) {
        return null;
    }
}
