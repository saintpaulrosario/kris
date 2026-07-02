package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayloadService {
    private final PayloadRepository payloadRepository;
    public Payload add(Word word, Word root, Script script, Language language, Dialect dialect, Text text, Content content, Integer row, String body, Integer rank) {

        Payload payload = payloadRepository
                .findByScriptAndLanguageAndDialectAndTextAndContent(script,language,dialect,text,content)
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
                                .value(body)
                        .build()));

        return payload;
    }
}
