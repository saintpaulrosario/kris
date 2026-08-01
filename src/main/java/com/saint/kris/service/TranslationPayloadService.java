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
public class TranslationPayloadService extends PayloadFacade<TranslationContent, TranslationPayload, WordPayloadDao> {
    private final WordPayloadRepository repository;
    private final DialectService dialectService;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public TranslationPayload add(TranslationContent content, String value) {
        TranslationPayload translationPayload = fetchByContent(content)
                .orElse(TranslationPayload.builder()
                        .ordinal(content.getOrdinal())
                        .value(value)
                        .build());

        translationPayload.getContents().add(content);
        translationPayload = repository.save(translationPayload);
        return translationPayload;
    }

    @Override
    public Optional<TranslationPayload> fetchByContent(TranslationContent content) {
        return repository.findByContents(content);
    }

    @Override
    public TranslationPayload update(TranslationContent content, Integer rank, Integer dialect) {
        TranslationPayload entity = fetchByContent(content).orElseThrow();
        Dialect dialectEntity = dialectService.fetchEntity(dialect).orElseGet(()-> dialectService.add(dialect,null,null));
        if (!entity.getDialects().contains(dialectEntity)){
            entity.getDialects().add(dialectEntity);
            entity = repository.save(entity);
        }
       return entity;
    }


    @Override
    public Optional<TranslationPayload> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<TranslationPayload> fetchEntity(Integer ordinal) {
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
