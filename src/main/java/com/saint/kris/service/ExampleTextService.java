package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleTextRepository;
import com.saint.kris.repository.TextRepository;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ExampleTextService extends TextService {
    private final ExampleTextRepository repository;

    public ExampleTextService(TextRepository textRepository, BaseService services, ExampleTextRepository repository) {
        super(textRepository, services);
        this.repository = repository;
    }


    public ExampleText add(Example word, Script script, Language language, Dialect dialect, Integer row, String payload, Integer rank) {
        try {
            ExampleText text = repository.findByScriptAndWord(script,word).orElse(ExampleText.builder()
                            .ordinal(word.getOrdinal())
                    .build());

            text.setWord(word);
            text.setScript(script);

            text = repository.save(text);
            getServices().getExampleContentService().add(word,script,language,dialect,text,row,payload,rank);
            return text;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Collection<TextDao> retrieveAll() {
        return super.retrieveAll();
    }
}
