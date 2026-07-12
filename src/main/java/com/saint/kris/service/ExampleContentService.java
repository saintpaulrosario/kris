package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.ExampleContentRepository;
import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Service;

@Service
public class ExampleContentService extends ContentService{
    private final ExampleContentRepository repository;

    public ExampleContentService(ContentRepository contentRepository, BaseService services, ExampleContentRepository repository) {
        super(contentRepository, services);
        this.repository = repository;
    }

    @Override
    public Content add(Word word, Script script, Language language, Dialect dialect, Text text, Integer row, String body, Integer rank) {

        try {
            ExampleContent content = repository.findByLanguageAndText(language,text)
                    .orElse(ExampleContent.builder()
                            .ordinal(text.getOrdinal())
                            .build());

            content.setWord(word);
            content.setScript(script);
            content.setLanguage(language);
            content.setText(text);

            content = repository.save(content);
            getServices().getExamplePayloadService().add(word,script,language,dialect,text,content,row,body,rank);

            return content;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }

    }
}
