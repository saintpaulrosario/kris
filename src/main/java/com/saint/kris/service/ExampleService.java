package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleRepository;
import jakarta.persistence.PersistenceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class ExampleService extends WordFacade {
    private final ExampleRepository repository;

    public ExampleService(BaseService services, ExampleRepository repository) {
        super(services);
        this.repository = repository;
    }


    @Override
    public Example add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect, Integer rank, String payload) {
        try {
            log.info("Adding example with row={}, ordinal={}, script={}, language={}, dialect={}, rank={}, payload={}", row, ordinal, script, language, dialect, payload, rank);

            Script scriptEntity = getServices().getScriptService().fetchEntity(script).orElseThrow();
            Language languageEntity = getServices().getLanguageService().fetchEntity(language).orElseThrow();
            Dialect dialectEntity = getServices().getDialectService().fetchEntity(dialect).orElseThrow();

            Example example = repository.findByOrdinal(ordinal)
                    .orElse(Example.builder().ordinal(ordinal)
                            .build());


            example = repository.save(example);

            getServices().getExampleTextService().add(example,scriptEntity,
                    languageEntity,dialectEntity,row,payload,rank);

            return example;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<ExampleDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<ExampleDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<ExampleDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<Example> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Example> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }


    public Example add(Example example, int script, int language, int dialect, int ordinal, int rank) {
        Word word =  getServices().getWordService().fetchEntity(ordinal).orElseThrow();
        example.getWords().add(word);
        example = repository.save(example);
        getServices().getExamplePayloadService().update(example,ordinal,script,language,dialect,rank);
        return example;
    }

}
