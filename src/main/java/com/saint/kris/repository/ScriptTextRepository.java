package com.saint.kris.repository;

import com.saint.kris.dao.ScriptTextDao;
import com.saint.kris.entity.ScriptText;
import com.saint.kris.repository.facade.TextRepositoryFacade;

public interface ScriptTextRepository extends TextRepositoryFacade<ScriptText, ScriptTextDao> {
}
