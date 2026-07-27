package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleContentRepository;
import jakarta.persistence.PersistenceException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExampleContentService extends ContentFacade<ExampleContent, ExampleContentDao,ExampleText> {
    private final ExampleContentRepository repository;

    public ExampleContentService(BaseService services, ExampleContentRepository repository) {
        super(services);
        this.repository = repository;
    }


    @Override
    public ExampleContent add(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect,String text) {
        try {
//            return  fetchByOrdinalAndScript(word.getOrdinal(),script)
//                    .orElseGet(()-> repository.save(ExampleContent.builder()
//                            .ordinal(text.getOrdinal())
//                            .text(text)
//                            .script(script)
//                            .word(word)
//                            .build()));
            return null;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<ExampleContent> fetchByOrdinalTextAndLanguage(Integer ordinal, ExampleText text, Word language) {
        return Optional.empty();
    }


    @Override
    public Optional<ExampleContent> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Optional<ExampleContent> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Optional<ExampleContentDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Optional<ExampleContentDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Collection<ExampleContentDao> fetchAll() {
        return repository.findAllProjectedByType("EXAMPLE");
    }

    @Override
    public Page<ExampleContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public ExampleContent add(Word word, Word script, Text textEntity, String text) {
        return null;
    }

    @Override
    public Optional<ExampleContent> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return repository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"EXAMPLE");
    }
}
