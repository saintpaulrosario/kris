package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import com.saint.kris.repository.PayloadRepository;
import jakarta.persistence.PersistenceException;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ExamplePayloadService extends  PayloadService{
    private final ExamplePayloadRepository repository;

    public ExamplePayloadService(PayloadRepository payloadRepository, BaseService services, PayloadRepository payloadRepository1, ExamplePayloadRepository repository) {
        super(payloadRepository, services);
        this.repository = repository;
    }


    @Transactional
    public ExamplePayload add(Word word, Script script, Language language, Dialect dialect, Text text, ExampleContent content, Integer row, String value, Integer rank) {

        try {
            ExamplePayload payload = repository
                    .findByRankAndDialectAndContent(rank, dialect, content)
                    .orElse(ExamplePayload.builder()
                            .ordinal(text.getOrdinal())
                            .rank(rank)
                            .word(word)
                            .script(script)
                            .text(text)
                            .content(content)
                            .language(language)
                            .dialect(dialect)
                            .build());

            payload.setRow(row);
            payload.setValue(value);

            payload = repository.save(payload);

            return payload;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    public ExamplePayload update(Example example, int ordinal, int script, int language, int dialect, int rank) {
        ExamplePayload payload = repository
                .findByOrdinalRankScriptLanguageDialect(ordinal,rank,script,language,dialect).orElseThrow();

        payload.getExamples().add(example);

        return repository.save(payload);
    }
}
