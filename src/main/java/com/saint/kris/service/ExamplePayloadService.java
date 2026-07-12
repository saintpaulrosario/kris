package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import com.saint.kris.repository.PayloadRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExamplePayloadService extends  PayloadService{
    private final ExamplePayloadRepository repository;

    public ExamplePayloadService(PayloadRepository payloadRepository, BaseService services, PayloadRepository payloadRepository1, ExamplePayloadRepository repository) {
        super(payloadRepository, services);

        this.repository = repository;
    }

    @Override
    public Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(int ordinal, int rank, Script script, Language language, Dialect dialect) {
        return repository.findByOrdinalRankScriptLanguageAndDialect(ordinal, rank, script, language, dialect);
    }

    @Override
    public Payload add(Word word, Script script, Language language, Dialect dialect, Text text, Content content, Integer row, String value, Integer rank) {

        return super.add(word, script, language, dialect, text, content, row, value, rank);
    }
}
