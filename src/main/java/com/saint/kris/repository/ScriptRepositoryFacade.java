package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface ScriptRepositoryFacade extends WordRepositoryFacade<Script, ScriptDao> {
}
