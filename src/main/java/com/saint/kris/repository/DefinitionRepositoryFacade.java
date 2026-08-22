package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface DefinitionRepositoryFacade extends WordRepositoryFacade<Definition, DefinitionDao> {
}
