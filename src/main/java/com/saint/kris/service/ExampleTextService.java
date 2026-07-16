package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ExampleTextRepository;
import com.saint.kris.repository.TextRepository;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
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
    public ExampleText add(Word word, Word script, Word language, Word dialect, Integer row, String payload, Integer rank, Integer root, Types type) {
        try {
            ExampleText text = findByOrdinalAndScript(word.getOrdinal(), script.getOrdinal()).orElse(ExampleText.builder()
                            .ordinal(word.getOrdinal()).word(word).script(script)
                    .build());


            text = repository.save(text);
           ExampleContent content =  getServices().getExampleContentService().add(word,script,language,dialect,text,row,payload,rank,root,type);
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
    public Optional<ExampleText> findByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScript(ordinal,script);
    }

    @Override
    public Collection<ExampleTextDao> fetchAll() {
        return repository.findAllProjectedBy();
    }
}
