package com.saint.kris.service;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ExampleTextRepository;
import jakarta.persistence.PersistenceException;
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
    public ExampleText add(Word word, Word script, Word language, Word dialect, Integer row, String payload, Integer rank, Integer root) {
        try {
            ExampleText text = fetchByOrdinalAndScript(word.getOrdinal(), script.getOrdinal()).orElse(ExampleText.builder()
                            .ordinal(word.getOrdinal()).word(word).script(script)
                    .build());


            text = repository.save(text);
           ExampleContent content =  getServices().getExampleContentService().add(word,script,language,dialect,text,row,payload,rank,root);
           text.getContents().add(content);
            return text;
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
}
