package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PayloadService {
    private final PayloadRepository payloadRepository;
    private final BaseService services;


    public Payload add(Word word, Payload root, Script script, Language language, Dialect dialect, Text text,
                       Content content, Integer row, String value, Integer rank) {

        Payload payload = payloadRepository
                .findByValueAndRankAndContent(value, rank, content)
                .orElse(Payload.builder()
                        .ordinal(text.getOrdinal())
                        .row(row)
                        .rank(rank)
                        .root(root)
                        .script(script)
                        .word(word)
                        .text(text)
                        .content(content)
                        .value(value)
                        .build());

        payload.setDialect(dialect);
        payload.setLanguage(language);

        payload = payloadRepository.save(payload);

        return payloadRepository.save(payload);
    }

    public Optional<PayloadDao> findBySku(UUID identifier) {
        return payloadRepository.findProjectedBySku(identifier);
    }


    public Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(int ordinal, int rank, Script script, Language language, Dialect dialect) {
        return payloadRepository.findByOrdinalRankScriptLanguageAndDialect(ordinal, rank, script, language, dialect);
    }


    public Collection<PayloadDao> findAll() {
        return payloadRepository.findAllProjectedBy();
    }

    public Collection<PayloadDao> findAllWithExamples() {
        return payloadRepository.findProjectedByExamplesNotEmpty();
    }
}
