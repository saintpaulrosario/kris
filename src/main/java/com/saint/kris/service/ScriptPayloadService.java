package com.saint.kris.service;

import com.saint.kris.dao.ScriptPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.ScriptPayload;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ScriptPayloadService extends PayloadService<ScriptPayload, ScriptPayloadDao> {


    public ScriptPayloadService(PayloadRepository<ScriptPayload, ScriptPayloadDao> repository, BaseService services) {
        super(repository, services);
    }

    @Override
    public ScriptPayload add(Content content, String value) {
        return null;
    }
}
