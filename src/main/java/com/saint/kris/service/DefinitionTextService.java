package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTextDao;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DefinitionTextRepository;
import com.saint.kris.repository.facade.TextRepository;
import org.springframework.stereotype.Service;

@Service
public class DefinitionTextService extends TextService<DefinitionText, DefinitionTextDao> {
    private final DefinitionTextRepository textRepository;
    private final DefinitionContentService contentService;
    private  final ScriptService scriptService;

    public DefinitionTextService(TextRepository<DefinitionText, DefinitionTextDao> repository, DefinitionTextRepository textRepository, DefinitionContentService contentService, ScriptService scriptService) {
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
