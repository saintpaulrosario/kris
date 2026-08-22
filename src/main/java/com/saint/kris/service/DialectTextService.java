package com.saint.kris.service;

import com.saint.kris.dao.DialectTextDao;
import com.saint.kris.entity.DialectText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DialectTextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectTextService extends TextServiceFacade<DialectText, DialectTextDao> {
    private final ScriptService scriptService;
    private final DialectTextRepositoryFacade repository;
    private final DialectContentService contentService;
    public DialectTextService(ScriptService scriptService,
                              DialectTextRepositoryFacade repository, DialectContentService contentService) {
        super(repository);
        this.scriptService = scriptService;
        this.repository = repository;
        this.contentService = contentService;
    }

    @Override
    public DialectText add(Word word, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        DialectText text = fetchByWordAndScript(word,scriptEntity).orElseGet(()-> repository.save(DialectText.builder()
                .ordinal(word.getOrdinal())
                .word(word)
                .script(scriptEntity)
                .build()));

        contentService.add(text,payload);
        return text;
    }
}
