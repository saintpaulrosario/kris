package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;

import java.util.Collection;
import java.util.Optional;

public interface DefinitionRepository extends WordRepositoryFacade<Definition, DefinitionDao> {

    Collection<DefinitionDao> findAllProjectedByTranslation(Word translation);

    DefinitionDao findProjectedByTranslation(Word translation);
}
