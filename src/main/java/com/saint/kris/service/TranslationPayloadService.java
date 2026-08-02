package com.saint.kris.service;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordPayloadRepository;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TranslationPayloadService extends PayloadFacade<TranslationText,TranslationContent, TranslationPayload,TranslationPayload, TranslationPayloadDao> {
    private final WordPayloadRepository repository;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public TranslationPayload add(Script script, TranslationText text, TranslationContent content, String value) {
        TranslationPayload payload = fetchByValueAndContent(value,content).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .text(text)
                        .script(script)
                        .value(value)
                .build());


       payload.getContents().add(content);
        payload = repository.save(payload);
        return payload;
    }

    private Optional<TranslationPayload> fetchByValueAndContent(String value,TranslationContent content) {
        return repository.findByValueAndContents(value,List.of(content));
    }


    @Override
    public Collection<TranslationPayload> update(
            TranslationText text,
            TranslationContent content,
            Language language,
            Dialect dialect,
            Integer rank) {

        Collection<TranslationPayload> payloads = fetchByContent(content);

        if (payloads.isEmpty()) {
            throw new RuntimeException();
        }

        TranslationPayload payload = payloads.stream()
                .filter(p -> p.getDialects().contains(dialect) && p.getLanguages().contains(language))
                .findAny()
                .orElse(null);

        if (ObjectUtils.isEmpty(payload)) {
            payloads.forEach(x -> {
                x.getDialects().add(dialect);
                x.getLanguages().add(language);
            });

            payloads = repository.saveAll(payloads);
        }

        return payloads;
    }


    @Override
    public Collection<TranslationPayload> fetchByContent(TranslationContent content) {
        return repository.findByContentsIn(List.of(content));
    }


    @Override
    public Optional<TranslationPayload> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<TranslationPayload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationPayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<TranslationPayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

}
