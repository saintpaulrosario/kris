package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import com.saint.kris.repository.PayloadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ExamplePayloadService extends  PayloadService{
    private final ExamplePayloadRepository repository;

    public ExamplePayloadService(PayloadRepository payloadRepository, BaseService services, PayloadRepository payloadRepository1, ExamplePayloadRepository repository) {
        super(payloadRepository, services);

        this.repository = repository;
    }


    @Transactional
    public ExamplePayload add(Example word, Script script, Language language, Dialect dialect, Text text, Content content, Integer row, String value, Integer rank) {
        ExamplePayload payload = repository
                .findByRankWordTextScriptLanguageAndDialect(rank,word, text, script,language,dialect)
                .orElse(ExamplePayload.builder()
                        .ordinal(text.getOrdinal())
                        .row(row)
                        .rank(rank)
                        .script(script)
                        .word(word)
                        .text(text)
                        .content(content)
                        .value(value)
                        .build());

        payload.setDialect(dialect);
        payload.setLanguage(language);

        payload = repository.save(payload);

        return payload;
    }
}
