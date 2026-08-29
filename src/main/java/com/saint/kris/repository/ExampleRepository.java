package com.saint.kris.repository;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface ExampleRepository extends WordRepositoryFacade<Example, ExampleDao> {
    ExampleDao findProjectedByDefinition(Word definition);
}
