package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ExampleContentRepository;
import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExampleContentService extends ContentFacade<ExampleContent, ExampleContentDao> {
    private final ExampleContentRepository repository;

    public ExampleContentService(BaseService services,ExampleContentRepository repository) {
        super(services);
        this.repository = repository;
    }


    @Override
    public ExampleContent add(Word word, Word script, Word language, Word dialect, Text text, Integer row, String body, Integer rank, Integer root, Types type) {

        try {
            ExampleContent content = findByOrdinalScriptAndLanguage(text.getOrdinal(),script.getOrdinal(),language.getOrdinal())
                    .orElseGet(()-> repository.save(ExampleContent.builder()
                            .ordinal(text.getOrdinal())
                            .language(language)
                            .text(text)
                            .script(script)
                            .word(word)
                            .build()));

            getServices().getExamplePayloadService().add(word,script,language,dialect,text,content,row,body,rank,root,type);

            return content;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Optional<ExampleContent> findByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return repository.findByOrdinalScriptLanguage(ordinal,script,language);
    }
}
