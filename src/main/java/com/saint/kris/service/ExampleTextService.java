package com.saint.kris.service;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleTextRepository;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleTextService extends TextServiceFacade<ExampleText, ExampleTextDao> {
    private final ExampleTextRepository repository;
    private final ExampleContentService contentService;
    private final ScriptService scriptService;

    public ExampleTextService(ExampleTextRepository repository, ExampleTextRepository repository1, ExampleContentService contentService, ScriptService scriptService) {
        super(repository);
        this.repository = repository1;
        this.contentService = contentService;
        this.scriptService = scriptService;
    }

    @Override
    public ExampleText add(Word word, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        ExampleText text = fetchByWordAndScript(word,scriptEntity)
                .orElseGet(()-> repository.save(ExampleText.builder()
                .ordinal(word.getOrdinal())
                .word(word)
                .script(scriptEntity)
                .build()));

        contentService.add(text,payload);
        return text;
    }
}
