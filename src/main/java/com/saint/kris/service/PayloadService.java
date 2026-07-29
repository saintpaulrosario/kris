package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PayloadService extends PayloadFacade<Word, WordPayload,PayloadDao> {
    private final PayloadRepositoryFacade<WordPayload,PayloadDao> repository;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public WordPayload add(Word word, Script script, Text text, Content content, String value) {
        WordPayload wordPayload = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
                .orElse(WordPayload.builder()
                        .ordinal(word.getOrdinal())
                        .word(word)
                        .text(text)
                        .content(content)
                        .script(script)
                        .value(value)
                        .build());

        wordPayload = repository.save(wordPayload);
        return wordPayload;
    }


    @Override
    public Optional<WordPayload> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayload> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<PayloadDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<PayloadDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayload> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

}
