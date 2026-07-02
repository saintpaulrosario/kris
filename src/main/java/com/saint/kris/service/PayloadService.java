package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayloadService {
    private final PayloadRepository payloadRepository;
    public Payload add(Word word, Word root, Script script, Language language, Dialect dialect, Text text,
                       Content content, Integer row, String value, Integer rank) {

        // find by content.. if payload with aforementioned content exists-> we assert the value and rank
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
                                .word(word)
                                .root(root)
                                .value(value)
                        .build()));

        return payload;
    }
}
