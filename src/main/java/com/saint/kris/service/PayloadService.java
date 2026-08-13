package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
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
    public Payload add(Content content, Integer dialect, String value) {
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
    public Collection<Payload> update( Content content,  Dialect dialect, Integer rank) {
        return List.of();
    }

    @Override
    public Payload addSound(Integer ordinal, Integer dialect, Integer sound) {
        return null;
    }

    @Override
    public Collection<IdentifierDao> fetchAll(Example<Payload> example) {
        return repository.getAllProjectedBy(example);
    }

    @Override
    public Collection<PayloadDao> fetchAllByContentLanguageAndDialects(UUID content, UUID language, List<UUID> dialects) {
        return repository.findAllByContent_SkuAndContent_Languages_SkuAndDialects_SkuIn(content,language,dialects);
    }

    @Override
    public Collection<PayloadDao> fetchAllByContentLanguage(UUID content, UUID language) {
        return repository.findAllByContent_SkuAndContent_Languages_SkuIs(content,language);
    }


    public Collection<PayloadDao> findAllByWord(UUID sku) {
        return repository.findAllProjectedByContent_text_word(sku);
    }


    public Collection<PayloadDao> findAllByContent(UUID sku) {
        return repository.findAllProjectedByContent_sku(sku);
    }
}
