package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.dao.ScriptDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ScriptService extends WordFacade<Script,ScriptDao> {
    private final ScriptRepository repository;

    public ScriptService(BaseService services,ScriptRepository scriptRepository) {
        super(services);
        this.repository = scriptRepository;
    }

    /***
     * add or update a script
     * @param row line number of the payload
     * @param ordinal ordinal identifier of the payload
     * @param payload the text value of the script
     * @return {@link Script}
     */

    @Override
    public Script add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect, Integer rank, String payload) {
        Script entity = fetchEntity(ordinal)
                .orElseGet(()-> repository.save(Script.builder()
                        .ordinal(ordinal)
                        .build()));


        getServices().getTextService().add(entity,entity,null,null, row, payload,rank);
        return entity;
    }

    @Override
    public Optional<ScriptDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<ScriptDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<ScriptDao> fetchAll() {
        return repository.findAllProjectedBy();
    }


    @Override
    public Optional<Script> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Script> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }
}
