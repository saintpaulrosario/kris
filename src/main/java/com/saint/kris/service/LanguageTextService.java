package com.saint.kris.service;

import com.saint.kris.dao.LanguageTextDao;
import com.saint.kris.entity.LanguageText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.LanguageTextRepository;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguageTextService extends TextServiceFacade<LanguageText, LanguageTextDao> {
    private final ScriptService scriptService;
    private final LanguageTextRepository repository;
    private final LanguageContentService contentService;
    public LanguageTextService(ScriptService scriptService, LanguageTextRepository repository,
                               LanguageContentService contentService) {
        super(repository);
        this.scriptService = scriptService;
        this.repository = repository;
        this.contentService = contentService;
    }

    @Override
    public LanguageText add(Word word, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        LanguageText text = fetchByWordAndScript(word,scriptEntity).orElse(LanguageText.builder()
                .ordinal(word.getOrdinal())
                .word(word)
                .script(scriptEntity)
                .build());

        text.getRows().clear();;
        text.getRows().addAll(word.getRows());
        text = repository.save(text);
        contentService.add(text,payload);
        return text;
    }
}
