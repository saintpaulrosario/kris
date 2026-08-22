package com.saint.kris.repository;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.Trait;
import com.saint.kris.repository.facade.TraitRepositoryFacade;

public interface TraitRepository extends TraitRepositoryFacade<Trait, TraitDao> {
}
