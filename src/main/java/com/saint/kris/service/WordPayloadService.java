package com.saint.kris.service;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.WordPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordPayloadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class WordPayloadService extends PayloadFacade<WordContent, WordPayload, WordPayloadDao> {
    private final WordPayloadRepository repository;
    private final DialectService dialectService;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public WordPayload add(WordContent content, String value) {
        WordPayload wordPayload = fetchByContent(content)
                .orElse(WordPayload.builder()
                        .ordinal(content.getOrdinal())
                        .value(value)
                        .build());

        wordPayload.getContents().add(content);
        wordPayload = repository.save(wordPayload);
        return wordPayload;
    }

    @Override
    public Optional<WordPayload> fetchByContent(WordContent content) {
        return repository.findByContents(content);
    }

    @Override
    public WordPayload update(WordContent content, Integer rank, Integer dialect) {
        WordPayload entity = fetchByContent(content).orElseThrow();
        Dialect dialectEntity = dialectService.fetchEntity(dialect).orElseGet(()-> dialectService.add(dialect,null,null));
        if (!entity.getDialects().contains(dialectEntity)){
            entity.getDialects().add(dialectEntity);
            entity = repository.save(entity);
        }
       return entity;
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
    public Optional<WordPayloadDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayloadDao> fetch(Integer ordinal) {
        return Optional.empty();
    }
}
