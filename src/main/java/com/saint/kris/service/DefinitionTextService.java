package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTextDao;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DefinitionTextRepository;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionTextService extends TextServiceFacade<DefinitionText, DefinitionTextDao> {
    private final DefinitionTextRepository repository;
    private final DefinitionContentService contentService;
    private  final ScriptService scriptService;

    public DefinitionTextService(DefinitionTextRepository repository, DefinitionContentService contentService, ScriptService scriptService) {
        super(repository);
        this.repository = repository;
        this.contentService = contentService;
        this.scriptService = scriptService;
    }


    @Override
    public DefinitionText add(Word definition, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();
        DefinitionText text = fetchByWordAndScript(definition,scriptEntity)
                .orElse(DefinitionText.builder()
                                .ordinal(definition.getOrdinal())
                                .word(definition)
                                .script(scriptEntity)
                        .build());

        text.getRows().addAll(definition.getRows());
        text = repository.save(text);
        contentService.add(text,payload);
        return text;
    }

}
