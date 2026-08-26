package com.saint.kris.service;

import com.saint.kris.dao.DialectTextDao;
import com.saint.kris.entity.DialectText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DialectTextRepository;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectTextService extends TextServiceFacade<DialectText, DialectTextDao> {
    private final ScriptService scriptService;
    private final DialectTextRepository repository;
    private final DialectContentService contentService;
    public DialectTextService(ScriptService scriptService,
                              DialectTextRepository repository, DialectContentService contentService) {
        super(repository);
        this.scriptService = scriptService;
        this.repository = repository;
        this.contentService = contentService;
    }

    @Override
    public DialectText add(Word word, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        DialectText text = fetchByWordAndScript(word,scriptEntity).orElse(DialectText.builder()
                .ordinal(word.getOrdinal())
                .word(word)
                .script(scriptEntity)
                .build());

        text.getRows().clear();
        text.getRows().addAll(word.getRows());
        text = repository.save(text);
        contentService.add(text,payload);
        return text;
    }
}
