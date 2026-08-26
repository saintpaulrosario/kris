package com.saint.kris.service;

import com.saint.kris.dao.ScriptTextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.ScriptText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptTextRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ScriptTextService extends TextServiceFacade<ScriptText, ScriptTextDao> {
    private final ScriptTextRepository repository;
    private final BaseService services;
    private final ScriptContentService contentService;
    public ScriptTextService(ScriptTextRepository repository, BaseService services, ScriptContentService contentService) {
        super(repository);
        this.services = services;
        this.contentService = contentService;
        this.repository= repository;
    }

    @Override
    public ScriptText add(Word word, Integer script, String payload) {
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();

        ScriptText text = fetchByWordAndScript(word,scriptEntity).orElse(ScriptText.builder()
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
