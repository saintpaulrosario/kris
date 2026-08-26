package com.saint.kris.service;

import com.saint.kris.dao.ScriptTraitDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.ScriptTrait;
import com.saint.kris.repository.ScriptTraitRepository;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ScriptTraitService extends TraitServiceFacade<ScriptTrait, ScriptTraitDao> {
  private final ScriptTraitRepository repository;

    public ScriptTraitService(ScriptTraitRepository repository) {
        super(repository);
        this.repository = repository;
    }



    @Override
    public ScriptTrait add(Integer row, Payload payload, Language language, Dialect dialect) {
        return null;
    }

}
