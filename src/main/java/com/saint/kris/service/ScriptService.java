package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Script;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.repository.ScriptRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ScriptService extends WordFacade<Script, ScriptDao> {
    private final ScriptRepository repository;

    public ScriptService(BaseService services, ScriptRepository repository) {
        super(services);
        this.repository = repository;
    }


    @Override
    public Optional<ScriptDao> fetch(Integer ordinal) {
       return null;
    }

    @Override
    public Optional<ScriptDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Collection<ScriptDao> fetchAll() {
        return List.of();
    }

    @Override
    public Page<ScriptDao> fetchAllByMaya(Types maya, Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<Script> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Script> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Page<ScriptDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Collection<ScriptDao> fetchByWord(UUID sku) {
        return List.of();
    }

    @Override
    public Script update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {
        return null;
    }

    @Override
    public Script update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect) {
        return null;
    }

    @Override
    public Script add(Integer ordinal, Integer mediumOrdinal, Integer mediumRank) {
        return null;
    }

    @Override
    public Script fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return null;
    }

    @Override
    public Script add(WordModel model) {
        return null;
    }
}
