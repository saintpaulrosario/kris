package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PayloadService {
    private final PayloadRepository payloadRepository;
    private final BaseService services;


    public Payload add(Word word, Word root, Script script, Language language, Dialect dialect, Text text,
                       Content content, Integer row, String value, Integer rank) {

        Payload payload = payloadRepository
                .findByValueAndRankAndContent(value,rank,content)
                .orElseGet(()->payloadRepository.save(Payload.builder()
                                .ordinal(text.getOrdinal())
                                .row(row)
                                .rank(rank)
                                .script(script)
                                .language(language)
                                .dialect(dialect)
                                .content(content)
                                 .text(text)
                                .word(word)
                                .root(root)
                                .value(value)
                        .build()));

        return payload;
    }

    public Optional<PayloadDao> findBySku(UUID identifier) {
        return payloadRepository.findProjectedBySku(identifier);
    }
}
