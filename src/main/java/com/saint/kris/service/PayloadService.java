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
    public Optional<Payload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<PayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<PayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Collection<Payload> fetchByContent(Content content) {
        //return repository.findAllProjectedBy
        return null;
    }

    @Override
    public Collection<Payload> update(Text text, Content content, Language language, Dialect dialect, Integer rank) {
        return List.of();
    }
}
