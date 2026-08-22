package com.saint.kris.repository;

import com.saint.kris.dao.ExampleTraitDao;
import com.saint.kris.entity.ExampleTrait;
import com.saint.kris.repository.facade.TraitRepositoryFacade;

public interface ExampleTraitRepository extends TraitRepositoryFacade<ExampleTrait, ExampleTraitDao> {
}
