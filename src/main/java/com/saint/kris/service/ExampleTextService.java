package com.saint.kris.service;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ExampleTextRepository;
import jakarta.persistence.PersistenceException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExampleTextService extends TextFacade<ExampleText, ExampleTextDao> {
    private final ExampleTextRepository repository;

    public ExampleTextService(BaseService services,ExampleTextRepository repository) {
        super(services);
        this.repository = repository;
    }


    @Override
    public ExampleText add(Word word, Word script,String payload) {
        try {
//            ExampleText text = fetch(word.getOrdinal()).orElseGet(()-> repository.save(ExampleText.builder()
//                            .ordinal(word.getOrdinal()).word(word).script(script)
//                    .build()));
//
//            return text;
            return null;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Optional<ExampleTextDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<ExampleTextDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<ExampleText> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<ExampleText> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<ExampleText> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }

    @Override
    public Collection<ExampleTextDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<ExampleText> fetchEntityAndText(Integer ordinal, String text) {
        return null;
    }

    @Override
    public Page<ExampleTextDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<ExampleText> fetchByOrdinalTextAndScript(Integer ordinal, String text,Integer script) {
        return Optional.empty();
    }
}
