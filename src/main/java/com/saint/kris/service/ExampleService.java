package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ExampleRepository;
import jakarta.persistence.PersistenceException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.NonUniqueResultException;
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
            Script scriptEntity = getServices().getScriptService().findEntityByOrdinal(script).orElseThrow();
            Language languageEntity =  getServices().getLanguageService().findByOrdinal(language).orElseThrow();
            Dialect dialectEntity = getServices().getDialectService().findByOrdinal(dialect).orElseThrow();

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
    Example fetchEntityByOrdinal(Integer ordinal) {
        return repository.findByOrdinal(ordinal).orElse(null);
    }


    public Example add(Example example, int script, int language, int dialect, int ordinal, int rank) {
        Word word =  Optional.ofNullable(getServices().getWordService().fetchEntityByOrdinal(ordinal)).orElseThrow();
        example.getWords().add(word);
        example = repository.save(example);
        getServices().getExamplePayloadService().update(example,ordinal,script,language,dialect,rank);
        return example;
    }


    public Optional<ExampleDao> findByOrdinal(Integer ordinalValue) {
        return repository.findProjectedByOrdinal(ordinalValue);
    }

    public Optional<ExampleDao> findBySku(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    public Collection<ExampleDao> findAll() {
        return repository.findAllProjectedBy();
    }
}
