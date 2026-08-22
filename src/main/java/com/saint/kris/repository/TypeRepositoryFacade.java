package com.saint.kris.repository;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface TypeRepositoryFacade extends WordRepositoryFacade<Type, TypeDao> {
}
