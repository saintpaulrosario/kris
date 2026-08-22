package com.saint.kris.service;

import com.saint.kris.dao.ScriptTraitDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.ScriptTrait;
import com.saint.kris.entity.TranslationTrait;
import com.saint.kris.repository.ScriptTraitRepository;
import com.saint.kris.repository.facade.TraitRepository;
import org.springframework.stereotype.Service;

@Service
public class ScriptTraitService extends TraitService<ScriptTrait, ScriptTraitDao>{
  private final ScriptTraitRepository repository;

    public ScriptTraitService(ScriptTraitRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public ScriptTrait add(Payload payload) {
        ScriptTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(ScriptTrait.builder()
                .ordinal(payload.getOrdinal())
                .payload(payload)
                .build()));
        return trait;
    }

    @Override
    public ScriptTrait update(Integer ordinal, Integer definition, Integer script, String value, Integer dialect) {
        return null;
    }
}
