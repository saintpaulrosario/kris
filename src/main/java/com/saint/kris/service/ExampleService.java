package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ExampleRepository;
import jakarta.persistence.PersistenceException;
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
@RequiredArgsConstructor
@Slf4j
public class ExampleService {
    private final BaseService services;
    private final ExampleRepository exampleRepository;


    public Example add(Integer row, Integer ordinal,
                        Integer script,
                       Integer language,
                       Integer dialect,
                       Integer word,
                       String text,Integer rank) {

        try {
            log.info("Adding example with row={}, ordinal={}, script={}, language={}, dialect={}, word={}, text={}, rank={}", row, ordinal, script, language, dialect, word, text, rank);


            Script scriptEntity = services.getScriptService().findEntityByOrdinal(script).orElseThrow();
            Language languageEntity =  services.getLanguageService().findByOrdinal(language).orElseThrow();
            Dialect dialectEntity = services.getDialectService().findByOrdinal(dialect).orElseThrow();
            Word wordEntity = services.getWordService().findByOrdinal(word).orElseThrow();

            Example example = exampleRepository.findByOrdinal(ordinal)
                    .orElse(Example.builder().ordinal(ordinal)
                            .build());

            // this is the word's payload
            Payload payload = services.getPayloadService()
                    .findByOrdinalRankScriptLanguageAndDialect(word, rank, scriptEntity,
                            languageEntity, dialectEntity).orElseThrow();


            example.getPayloads().add(payload);
            example.getWords().add(wordEntity);

            example = exampleRepository.save(example);

            services.getExampleTextService().add(example,scriptEntity,
                    languageEntity,dialectEntity,row,text,rank);

            return example;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<ExampleDao> findByOrdinal(Integer ordinalValue) {
        return exampleRepository.findProjectedByOrdinal(ordinalValue);
    }

    public Optional<ExampleDao> findBySku(UUID sku) {
        return exampleRepository.findProjectedBySku(sku);
    }

    public Collection<ExampleDao> findAll() {
        return exampleRepository.findAllProjectedBy();
    }
}
