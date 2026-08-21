package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.ScriptPayloadDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.ScriptPayload;
import com.saint.kris.repository.facade.PayloadRepository;

public interface ScriptPayloadRepository extends PayloadRepository<ScriptPayload, ScriptPayloadDao> {
}
