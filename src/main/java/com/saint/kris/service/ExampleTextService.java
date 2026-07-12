package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleTextRepository;
import com.saint.kris.repository.TextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ExampleTextService extends TextService {
    private final ExampleTextRepository repository;

    public ExampleTextService(TextRepository textRepository, BaseService services, ExampleTextRepository repository) {
        super(textRepository, services);
        this.repository = repository;
    }


    @Override
    public Text add(Word word, Script script, Language language, Dialect dialect, Integer row, String payload, Integer rank) {
        ExampleText text = repository.findByWord(word).orElse(ExampleText.builder()
                        .ordinal(word.getOrdinal())
                .build());

        text.setWord(word);
        text.setScript(script);

        text = repository.save(text);
        getServices().getExampleContentService().add(word,script,language,dialect,text,row,payload,rank);
        return text;
    }

    @Override
    public Collection<TextDao> retrieveAll() {
        return super.retrieveAll();
    }
}
