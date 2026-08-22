package com.saint.kris.repository;

import com.saint.kris.dao.ScriptTextDao;
import com.saint.kris.entity.ScriptText;
import com.saint.kris.repository.facade.TextRepository;
import com.saint.kris.repository.facade.WordRepository;

public interface ScriptTextRepository extends TextRepository<ScriptText, ScriptTextDao> {
}
