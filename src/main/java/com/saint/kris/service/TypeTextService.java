package com.saint.kris.service;

import com.saint.kris.dao.TypeTextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.ScriptText;
import com.saint.kris.entity.TypeText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TypeTextRepository;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TypeTextService extends TextServiceFacade<TypeText, TypeTextDao> {
    private final ScriptService scriptService;
    private final TypeTextRepository repository;
    private final TypeContentService contentService;



    public TypeTextService(ScriptService scriptService, TypeTextRepository repository, TypeContentService service) {
        super(repository);
        this.scriptService = scriptService;
        this.repository = repository;
        this.contentService = service;
    }

    @Override
    public TypeText add(Word word, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();

        TypeText text = fetchByWordAndScript(word,scriptEntity).orElse(TypeText.builder()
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
