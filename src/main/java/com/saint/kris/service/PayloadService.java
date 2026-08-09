package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PayloadService extends PayloadFacade<Text, Content, Payload, PayloadDao> {
    private final PayloadRepository repository;
    @Override
    public Payload add(Script script, Text text, Content content, String value) {
        return null;
    }

    @Override
    public Optional<Payload> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Collection<Payload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<PayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<PayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }


    @Override
    public Collection<Payload> update(Text text, Content content, Language language, Dialect dialect, Integer rank) {
        return List.of();
    }

    @Override
    public Payload addSound(Integer ordinal, Integer dialect, Integer sound) {
        return null;
    }

    @Override
    public Optional<Payload> fetchByOrdinalScriptAndValue(Integer ordinal, Integer script, String value) {
        return Optional.empty();
    }

    @Override
    public Collection<Payload> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return List.of();
    }

}
