package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTextDao;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DefinitionTextRepositoryFacade;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionTextService extends TextServiceFacade<DefinitionText, DefinitionTextDao> {
    private final DefinitionTextRepositoryFacade textRepository;
    private final DefinitionContentService contentService;
    private  final ScriptService scriptService;

    public DefinitionTextService(TextRepositoryFacade<DefinitionText, DefinitionTextDao> repository, DefinitionTextRepositoryFacade textRepository, DefinitionContentService contentService, ScriptService scriptService) {
        super(repository);
        this.textRepository = textRepository;
        this.contentService = contentService;
        this.scriptService = scriptService;
    }

    @Override
    public DefinitionText add(Word definition, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();
        DefinitionText text = textRepository.findByWordAndScript(definition,scriptEntity)
                .orElseGet(()-> textRepository.save(DefinitionText.builder()
                                .ordinal(definition.getOrdinal())
                                .word(definition)
                                .script(scriptEntity)
                        .build()));
        contentService.add(text,payload);
        return text;
    }

}
