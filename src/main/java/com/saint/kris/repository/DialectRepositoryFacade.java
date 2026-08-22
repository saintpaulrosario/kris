package com.saint.kris.repository;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface DialectRepositoryFacade extends WordRepositoryFacade<Dialect, DialectDao> {
}
