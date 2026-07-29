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
public class PayloadService extends PayloadFacade<Word,Payload,PayloadDao> {
    private final PayloadRepositoryFacade<Payload,PayloadDao> repository;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public Payload add(Word word,Script script, Text text, Content content, String value) {
        Payload payload = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
                .orElse(Payload.builder()
                        .ordinal(word.getOrdinal())
                        .word(word)
                        .text(text)
                        .content(content)
                        .script(script)
                        .value(value)
                        .build());

        payload = repository.save(payload);
        return payload;
    }


    @Override
    public Optional<Payload> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<Payload> fetchEntity(Integer ordinal) {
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
    public Optional<Payload> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

}
