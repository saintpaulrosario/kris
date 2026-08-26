package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationTextRepository;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TranslationTextService extends TextServiceFacade<TranslationText, TranslationTextDao> {
   private final TranslationTextRepository repository;
   private final TranslationContentService contentService;
   private final ScriptService scriptService;

    public TranslationTextService(TextRepositoryFacade<TranslationText, TranslationTextDao> repository, TranslationTextRepository repository1, TranslationContentService contentService, ScriptService scriptService) {
        super(repository);
        this.repository = repository1;
        this.contentService = contentService;
        this.scriptService = scriptService;
    }


    /***
     * add a text for a word
     * @param word persisted {@link Translation}
     * @param script persisted {@link Script}
     * @param payload of the word
     * @return instance of persisted word's text {@link Text}
     */
    @Override
    public TranslationText add(Word word, Integer script,String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        TranslationText text = fetchByWordAndScript(word,scriptEntity).orElse(TranslationText.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(scriptEntity)
                .build());

        text.getRows().addAll(word.getRows());
        text = repository.save(text);
        contentService.add(text,payload);
        return text;
    }

}
