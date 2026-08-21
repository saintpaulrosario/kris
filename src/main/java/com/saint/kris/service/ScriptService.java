package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScriptService extends WordService<Script, ScriptDao> {
    private final ScriptRepository repository;
    private final BaseService services;

    public ScriptService(WordRepository<Script, ScriptDao> repository, ScriptRepository repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }


    @Transactional
    @Override
    public Script add(Integer ordinal, Integer script, String payload) {
        try {
            Script entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Script.builder()
                            .ordinal(ordinal)
                    .build()));
            services.getTranslationTextService().add(entity,script,payload);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
